from collections import deque

def ladderLength(begin_word: str, end_word: str, word_list: list[str]) -> int:
    word_set = set(word_list)  
    if end_word not in word_set:
        return 0
    
    queue = deque([(begin_word, 1)]) 
    
    while queue:
        word, length = queue.popleft()
        
        if word == end_word:
            return length

        for i in range(len(word)):
            for c in "abcdefghijklmnopqrstuvwxyz":
                new_word = word[:i] + c + word[i+1:]
                if new_word in word_set:
                    word_set.remove(new_word)  # mark as visited
                    queue.append((new_word, length + 1))
    
    return 0

begin_word = "hit"
end_word = "cog"
word_list = ["hot", "dot", "dog", "lot", "log", "cog"]

print(ladderLength(begin_word, end_word, word_list))  # Output: 5
