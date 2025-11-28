//
//
//  Name:       Perez, Jacob
//  Project:    4
//  Due:        12/06
//  Course:     cs-2400-01-f24
//
//  Description: A directed graph implementation

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Graph<T> implements GraphInterface<T> {

    private final DictionaryInterface<T, VertexInterface<T>> verticies;
    private int edgeCount;

    public Graph() {
        verticies = new HashedDictionary<>();
        edgeCount = 0;
    }

    @Override
    public boolean addVertex(T vertexLabel) {
        VertexInterface<T> addOutcome = verticies.add(vertexLabel, new Vertex<>(vertexLabel));
        return addOutcome == null;
    }

    @Override
    public boolean addEdge(T begin, T end) {
        return addEdge(begin, end, 0.0);
    }

    @Override
    public boolean addEdge(T begin, T end, double edgeWeight) {
        boolean result = false;
        VertexInterface<T> beginVertex = verticies.getValue(begin);
        VertexInterface<T> endVertex = verticies.getValue(end);
        if ((beginVertex != null) && (endVertex != null)) {
            result = (beginVertex.connect(endVertex, edgeWeight)) && (endVertex.connect(beginVertex, edgeWeight));

        }
        if (result) {
            edgeCount += 2;
        }
        return result;
    }

    @Override
    public boolean hasEdge(T begin, T end) {
        boolean found = false;
        VertexInterface<T> beginVertex = verticies.getValue(begin);
        VertexInterface<T> endVertex = verticies.getValue(end);
        if ((beginVertex != null) && (endVertex != null)) {
            Iterator<VertexInterface<T>> neighbors = beginVertex.getNeighborIterator();
            while (!found && neighbors.hasNext()) {
                VertexInterface<T> neighbor = neighbors.next();
                if (endVertex.equals(neighbor)) {
                    found = true;
                }
            }
        }
        return found;
    }

    @Override
    public boolean isEmpty() {
        return verticies.isEmpty();
    }

    @Override
    public int getNumberOfVertices() {
        return verticies.getSize();
    }

    @Override
    public void clear() {
        verticies.clear();
        edgeCount = 0;
    }

    @Override
    public int getEdgeCount() {
        return edgeCount;
    }

    @Override
    public QueueInterface<T> getBreadthFirstTraversal(T origin) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public QueueInterface<T> getDepthFirstTraversal(T origin) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public int getShortestPath(T begin, T end, StackInterface<T> path) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public double getCheapestPath(T begin, T end, StackInterface<T> path) {
        resetVerticies();
        boolean done = false;
        VertexInterface<T> beginVertex = verticies.getValue(begin);
        VertexInterface<T> endVertex = verticies.getValue(end);
        PriorityQueueInterface<EntryPQ> pq = new PriorityQueue<>();

        pq.add(new EntryPQ(beginVertex, 0, null));

        while (!done && !pq.isEmpty()) {
            EntryPQ frontEntry = pq.remove();
            VertexInterface<T> frontVertex = frontEntry.vertex;
            if (!frontVertex.isVisited()) {

                frontVertex.visit();
                frontVertex.setCost(frontEntry.cost);
                frontVertex.setPredecessor(frontEntry.predecessor);

                if (frontVertex.equals(endVertex)) {
                    done = true;
                } else {
                    Iterator<VertexInterface<T>> neighborIterator = frontVertex.getNeighborIterator();
                    Iterator<Double> weightIterator = frontVertex.getWeightIterator();
                    while (neighborIterator.hasNext()) {
                        VertexInterface<T> nextVertex = neighborIterator.next();
                        double weightOfNeighbor = weightIterator.next();
                        if (!nextVertex.isVisited()) {
                            double nextCost = (weightOfNeighbor + frontVertex.getCost());
                            pq.add(new EntryPQ(nextVertex, nextCost, frontVertex));
                        }
                    }
                }
            }
        }
        double pathCost = endVertex.getCost();
        path.push(endVertex.getLable());
        VertexInterface<T> vertex = endVertex;
        while (vertex.hasPredecessor()) {
            vertex = vertex.getPredecessor();
            path.push(vertex.getLable());
        }
        return pathCost;
    }

    protected void resetVerticies() {
        Iterator<VertexInterface<T>> vertexIterator = verticies.getValueIterator();

        while (vertexIterator.hasNext()) {
            VertexInterface<T> nextVertex = vertexIterator.next();
            nextVertex.unvisit();
            nextVertex.setCost(0);
            nextVertex.setPredecessor(null);
        }

    }


    protected class Vertex<T> implements VertexInterface<T> {
        private final T label;
        private final LinkedListWithIteratorInterface<Edge> edgeList;
        private boolean visited;
        private VertexInterface<T> previousVertex;
        private double cost;

        public Vertex(T vertexLabel) {
            label = vertexLabel;
            edgeList = new LinkedListWithIterator<>();
            visited = false;
            previousVertex = null;
            cost = 0;

        }

        @Override
        public boolean connect(VertexInterface<T> endVertex) {
            return connect(endVertex, 0);
        }

        public boolean connect(VertexInterface<T> endVertex, double edgeWeight) {
            boolean result = false;

            if (!this.equals(endVertex)) {
                Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
                boolean duplicateEdge = false;

                while (!duplicateEdge && neighbors.hasNext()) {
                    VertexInterface<T> neighbor = neighbors.next();
                    if (endVertex.equals(neighbor))
                        duplicateEdge = true;
                }

                if (!duplicateEdge) {
                    edgeList.add(new Edge(endVertex, edgeWeight));
                    result = true;
                }
            }
            return result;
        }

        public VertexInterface<T> getUnvisitedNeighbor() {
            VertexInterface<T> result = null;
            Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
            while (neighbors.hasNext() && (result == null)) {
                VertexInterface<T> nextNeighbor = neighbors.next();
                if (!nextNeighbor.isVisited())
                    result = nextNeighbor;
            }
            return result;
        }

        @Override
        public T getLable() {
            return label;
        }

        @Override
        public void visit() {
            visited = true;
        }

        @Override
        public void unvisit() {
            visited = false;
        }

        @Override
        public boolean isVisited() {
            return visited;
        }


        @Override
        public Iterator<VertexInterface<T>> getNeighborIterator() {
            return new NeighborIterator();
        }

        @Override
        public Iterator<Double> getWeightIterator() {
            return new WeightIterator();
        }

        @Override
        public boolean hasNeighbor() {
            return !edgeList.isEmpty();
        }

        @Override
        public VertexInterface<T> getPredecessor() {
            return previousVertex;
        }

        @Override
        public void setPredecessor(VertexInterface<T> predecessor) {
            previousVertex = predecessor;
        }

        @Override
        public boolean hasPredecessor() {
            return previousVertex != null;
        }

        @Override
        public double getCost() {
            return cost;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override
        public void setCost(double newCost) {
            cost = newCost;
        }

        public boolean equals(Object other) {
            boolean result;

            if ((other == null) || (getClass() != other.getClass()))
                return false;
            else {
                @SuppressWarnings("unchecked")
                VertexInterface<T> otherVertex = (VertexInterface<T>) other;
                result = label.equals((otherVertex.getLable()));
            }
            return result;
        }

        private class NeighborIterator implements Iterator<VertexInterface<T>> {
            private final Iterator<Edge> edges;

            private NeighborIterator() {
                edges = edgeList.getIterator();
            }

            @Override
            public boolean hasNext() {
                return edges.hasNext();
            }

            public VertexInterface<T> next() {
                VertexInterface<T> nextNeighbor = null;

                if (edges.hasNext()) {
                    Edge edgeToNextNeighbor = edges.next();
                    nextNeighbor = edgeToNextNeighbor.getEndVertex();
                } else {
                    throw new NoSuchElementException();
                }
                return nextNeighbor;
            }

            public boolean hasNeighbor() {
                return !edgeList.isEmpty();
            }

            public VertexInterface<T> getUnvisitedNeighbor() {
                VertexInterface<T> result = null;

                Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
                while (neighbors.hasNext() && (result == null)) {
                    VertexInterface<T> nextNeighbor = neighbors.next();
                    if (!nextNeighbor.isVisited())
                        result = nextNeighbor;
                }
                return result;
            }
        }

        private class WeightIterator implements Iterator<Double> {
            private final Iterator<Edge> edges;

            private WeightIterator() {
                edges = edgeList.getIterator();
            }

            @Override
            public boolean hasNext() {
                return edges.hasNext();
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return edges.next().getWeight();
            }
        }


        protected class Edge {
            private final VertexInterface<T> vertex;
            private final double weight;

            protected Edge(VertexInterface<T> endVertex, double edgeWeight) {
                vertex = endVertex;
                weight = edgeWeight;
            }

            protected Edge(VertexInterface<T> endVertex) {
                vertex = endVertex;
                weight = 0;
            }

            protected VertexInterface<T> getEndVertex() {
                return vertex;
            }

            protected double getWeight() {
                return weight;
            }
        }

    }

    private class EntryPQ implements Comparable<EntryPQ> {
        VertexInterface<T> vertex;
        double cost;
        VertexInterface<T> predecessor;

        public EntryPQ(VertexInterface<T> v, double c, VertexInterface<T> p) {
            vertex = v;
            cost = c;
            predecessor = p;
        }

        @Override
        public int compareTo(EntryPQ o) {
            return Double.compare(cost, o.cost);
        }
    }


}
