#include <iostream>
#include <vector>
using namespace std;

class Graph {
    int V; 
    vector<vector<int>> adj; 

public:
    Graph(int V) : V(V), adj(V) {}

    // BUG FIX: addEdge() function was missing
    // Adds an edge from vertex u to vertex v (undirected graph example)
    void addEdge(int u, int v) {
        adj[u].push_back(v);
        adj[v].push_back(u); // comment this line if you want a directed graph
    }

    void printGraph() {
        for (int i = 0; i < V; ++i) {
            cout << "Vertex " << i << ":";
            for (int j : adj[i])
                cout << " " << j;
            cout << endl;
        }
    }
};

int main() {
    int V = 5;
    Graph g(V);

    // ERROR (before): addEdge() was called but not defined
    g.addEdge(0, 1);
    g.addEdge(0, 4);
    g.addEdge(1, 2);
    g.addEdge(1, 3);
    g.addEdge(1, 4);
    g.addEdge(2, 3);
    g.addEdge(3, 4);

    g.printGraph();

    return 0;
}
