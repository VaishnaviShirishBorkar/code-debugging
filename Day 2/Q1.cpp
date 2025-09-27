#include <iostream>
#include <vector>
#include <unordered_map>
using namespace std;

// Function to find pairs for each target
vector<pair<int,int>> twoSumMultipleTargets(vector<int>& nums, vector<int>& targets) {
    vector<pair<int,int>> result;

    unordered_map<int,int> mp;
    for (int i = 0; i < nums.size(); i++) {
        mp[nums[i]] = i;
    }
    for (int t : targets) {
        bool found = false;
        for (int i = 0; i < nums.size(); i++) {
            int complement = t - nums[i];
            if (mp.count(complement) && mp[complement] != i) {
                result.push_back({i, mp[complement]});
                found = true;
                break; 
            }
        }
        if (!found) {
            result.push_back({-1, -1});
        }
    }

    return result;
}

int main() {
    vector<int> nums = {2, 7, 11, 15};
    vector<int> targets = {9, 26, 18};

    vector<pair<int,int>> ans = twoSumMultipleTargets(nums, targets);

    cout << "Output: {";
    for (int i = 0; i < ans.size(); i++) {
        cout << "{" << ans[i].first << "," << ans[i].second << "}";
        if (i != ans.size()-1) cout << ",";
    }
    cout << "}" << endl;

    return 0;
}
