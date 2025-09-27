from collections import Counter

def minWindow(s, t):
    if not s or not t:
        return ""

    need, missing = Counter(t), len(t)
    left = start = end = 0

    for right, ch in enumerate(s, 1):

        if need[ch] > 0:
            missing -= 1
        need[ch] -= 1

        if missing == 0:
  
            while left < right and need[s[left]] < 0:
                need[s[left]] += 1
                left += 1
            
            if end == 0 or right - left < end - start:
                start, end = left, right

    return s[start:end] if end != 0 else ""

s = "ADOBECODEBANC"
t = "ABC"
print(minWindow(s, t))  # Output: "BANC"