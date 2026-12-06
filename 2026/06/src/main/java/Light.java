
import java.util.ArrayList;

public class Light {

    private final String id;
    private final ArrayList<Light> connections = new ArrayList<>();

    public Light(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public ArrayList<Light> getConnections() {
        return this.connections;
    }

    public int getConnectionsCount() {
        return this.connections.size();
    }

    public boolean isConnectedTo(Light l) {
        return connections.contains(l);
    }

    public void connect(Light l) {
        if (!this.isConnectedTo(l)) {
            this.connections.add(l);
        }
    }

    public boolean isCorner() {
        return this.getConnectionsCount() == 2;
    }

    public boolean isEdge() {
        return this.getConnectionsCount() <= 3;
    }

    public Light getNextEdgeConnection(Light previous) {
        for (Light l : this.connections) {
            if (previous != l && l.isEdge()) {
                return l;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return this.getId();
    }
}
