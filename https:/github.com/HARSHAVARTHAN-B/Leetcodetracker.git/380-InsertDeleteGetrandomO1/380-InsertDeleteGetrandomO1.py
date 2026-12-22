# Last updated: 12/22/2026, 2:26:23 PM
import random

class RandomizedSet:

    def __init__(self):
        self.arr = []
        self.map = {}
        self.length = 0

    def insert(self, val: int) -> bool:
        if val not in self.map:
            self.arr.append(val)
            self.map[val] = self.length
            self.length += 1
            return True
        return False

    def remove(self, val: int) -> bool:
        if val in self.map:
            remove_element_index = self.map[val]
            last_element = self.arr[-1]
            self.map[last_element] = remove_element_index
            self.arr[remove_element_index] = last_element
            del self.map[val]
            self.arr.pop()
            self.length -= 1
            return True
        return False

    def getRandom(self) -> int:
        index = random.randrange(self.length)
        return self.arr[index]