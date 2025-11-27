#include <iostream>
#include <vector>
#include <limits>
#include <climits>
#include <queue>
#include <iterator>

using namespace std;

#define INF INT_MAX  // Representing infinity

// Function to perform Dijkstra's algorithm
void dijkstra(const std::vector<std::vector<std::pair<int, int>>>& graph, int src) {
    int V = static_cast<int>(graph.size()); // Number of nodes
    vector<int> dist(V, INF);  // Distance vector
    vector<int> parent(V, -1); // For tracking path
    priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> pq;

    dist[src] = 0;
    pq.push({0, src}); // {distance, node}

    while (!pq.empty()) {
        int u = pq.top().second; // current node
        pq.pop();

        for (const auto& neighbor : graph[u]) {
            int v = neighbor.first;  // Neighbor node
            int weight = neighbor.second;

            if (dist[v] > dist[u] + weight) {
                dist[v] = dist[u] + weight;
                parent[v] = u;
                pq.push({dist[v], v});
            }
        }
    }

    // Output: Shortest path from source to every node
    cout << "\nShortest distances from source node " << src << ":\n";
    for (int i = 0; i < V; i++) {
        cout << "To node " << i << " -> Distance: " << dist[i];

        // Print path
        cout << " | Path: ";
        vector<int> path;
        for (int v = i; v != -1; v = parent[v])
            path.insert(path.begin(), v);
        for (int j = 0; j < path.size(); j++) {
            cout << path[j];
            if (j != path.size() - 1) cout << " -> ";
        }
        cout << "\n";
    }
}

int main() {
    int V, E;
    cout << "Enter number of nodes (routers): ";
    cin >> V;

    cout << "Enter number of links (edges): ";
    cin >> E;

    vector<vector<pair<int, int>>> graph(V); // Adjacency list: node -> [(neighbor, cost)]

    cout << "Enter each link in format: <source> <destination> <cost>\n";
    for (int i = 0; i < E; i++) {
        int u, v, w;
        cin >> u >> v >> w;
        graph[u].push_back({v, w});
        graph[v].push_back({u, w}); // OSPF uses bidirectional links
    }

    int source;
    cout << "Enter source router/node: ";
    cin >> source;

    dijkstra(graph, source);

    return 0;
}

/*
Enter number of nodes (routers): 5
Enter number of links (edges): 6
Enter each link in format: <source> <destination> <cost>
0 1 2
0 2 5
1 2 1
1 3 3
2 3 2
3 4 1
Enter source router/node: 0

Shortest distances from source node 0:
To node 0 -> Distance: 0 | Path: 0
To node 1 -> Distance: 2 | Path: 0 -> 1
To node 2 -> Distance: 3 | Path: 0 -> 1 -> 2
To node 3 -> Distance: 5 | Path: 0 -> 1 -> 3
To node 4 -> Distance: 6 | Path: 0 -> 1 -> 3 -> 4
*/
