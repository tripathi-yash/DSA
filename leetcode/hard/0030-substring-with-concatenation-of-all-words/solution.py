class Solution:

    def is_freq_Equal(self, map_S : dict , map_W : dict) -> bool:

        if(len(map_S) != len(map_W)):
            return False

        for k,v in map_W.items():
            if(map_S.get(k) != v):
                return False

        return True  

    def findSubstring(self, s: str, words: List[str]) -> List[int]:
        
        word_len = len(words[0])
        total_words = len(words)
        n =  total_words * word_len

        map_W = {}
        for word in words:
                map_W[word] = map_W.get(word,0)+1

        ans = []
        for left_offset in range(0,len(s)-n+1):
            map_S = {}

            # createa a window of n from starting left_offset
            for right in range(left_offset, left_offset+n, word_len): 
                w = s[right : right+word_len] # makes a word of word_len
                
                if(w not in map_W):
                    break
                map_S[w] = map_S.get(w,0)+1

            if(self.is_freq_Equal(map_S,map_W)):
                ans.append(left_offset)

        return ans




