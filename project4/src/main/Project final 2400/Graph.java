import java.util.Iterator;

public class Graph<T> implements GraphInterface<T> {
    private DictionaryInterface<T, VertexInterface<T>> vertices;
    private int edgeCount;

    public Graph() {
        vertices = new Dictionary<>();
        edgeCount = 0;
    } // end default constructor

    @Override
    public boolean addVertex(T vertexLabel) {
        VertexInterface<T> addOutcome = vertices.add(vertexLabel, new Vertex<>(vertexLabel));
        return addOutcome == null; // Was addition to dictionary successful?
    }

    @Override
    public boolean addEdge(T begin, T end, double edgeWeight) {
        boolean result = false;
        VertexInterface<T> beginVertex = vertices.getValue(begin);
        VertexInterface<T> endVertex = vertices.getValue(end);
        if ((beginVertex != null) && (endVertex != null)) {
            result = beginVertex.connect(endVertex, edgeWeight);
        }
        if (result) {
            edgeCount++;
        }
        return result;
    }

    @Override
    public boolean addEdge(T begin, T end) {
        return addEdge(begin, end, 0);
    }

    @Override
    public boolean hasEdge(T begin, T end) {
        boolean found = false;
        VertexInterface<T> beginVertex = vertices.getValue(begin);
        VertexInterface<T> endVertex = vertices.getValue(end);
        if ((beginVertex != null) && (endVertex != null)) {
            Iterator<VertexInterface<T>> neighbors = beginVertex.getNeighborIterator();
            while (!found && neighbors.hasNext()) {
                VertexInterface<T> nextNeighbor = neighbors.next();
                if (endVertex.equals(nextNeighbor)) {
                    found = true;
                }
            } // end while
        } // end if
        return found;
    }

    @Override
    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    @Override
    public int getNumberOfVertices() {
        return vertices.getSize();
    }

    @Override
    public int getNumberOfEdges() {
        return edgeCount;
    }

    @Override
    public void clear() {
        vertices.clear();
        edgeCount = 0;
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
        public int compareTo(EntryPQ other) {
            return (int) other.cost;
        }
    }

    @Override
    public double getCheapestPath(T begin, T end, StackInterface<T> path) {
        PriorityQueue<EntryPQ> priorityQueue = new PriorityQueue<>();
        VertexInterface<T> originVertex = vertices.getValue(begin);
        VertexInterface<T> endVertex = vertices.getValue(end);
        priorityQueue.add(new EntryPQ(originVertex, 0, null));
        boolean done = false;
        while (!done && !priorityQueue.isEmpty()) {
            EntryPQ frontEntry = priorityQueue.remove();
            VertexInterface<T> frontVertex = frontEntry.vertex;
            if (!frontVertex.isVisited()) {
                frontVertex.visit();
                frontVertex.setCost(frontEntry.cost);
                frontVertex.setPredecessor(frontEntry.predecessor);

                if (frontVertex.equals(endVertex)) {
                    done = true;
                } else {
                    Iterator<VertexInterface<T>> iterator = frontVertex.getNeighborIterator();
                    Iterator<Double> iterator2 = frontVertex.getWeightIterator();
                    while (iterator.hasNext()) {
                        VertexInterface<T> nextNeighbor = iterator.next();
                        double weightOfEdgeToNeighbor = iterator2.next();
                        if (!nextNeighbor.isVisited()) {
                            double nextCost = (weightOfEdgeToNeighbor + frontVertex.getCost());
                            priorityQueue.add(new EntryPQ(nextNeighbor, nextCost, frontVertex));
                        }
                    }
                }
            }
        }

        // Construct the cheapest path
        double pathCost = endVertex.getCost();
        path.push(endVertex.getLabel());
        VertexInterface<T> vertex = endVertex;

        while (vertex.hasPredecessor()) {
            vertex = vertex.getPredecessor();
            path.push(vertex.getLabel()); // Add to the front of the path
        }

        return pathCost;
    }

    @Override
    public PriorityQueueInterface<T> getBreadthFirstTraversal(T origin) {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    @Override
    public PriorityQueueInterface<T> getDepthFirstTraversal(T origin) {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    @Override
    public StackInterface<T> getTopologicalOrder() {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    @Override
    public int getShortestPath(T begin, T end, StackInterface<T> path) {
        throw new UnsupportedOperationException("This operation is not implemented");
    }


}

