class Listnode:
    def __init__(self,key):
        self.key=key
        self.next=None

class MyHashSet(object):
    def __init__(self,):
        self.set=[Listnode(0) for i in range(769)]

    def add(self, key):
        index = key%len(self.set)
        a=self.set[index]
        while a.next:
            if a.next.key==key:
                return
            a=a.next
            a.next=Listnode(key)

    def remove(self, key):
        index = key%len(self.set)
        a=self.set[index]
        while a.next:
            if a.next.key==key:
                a.next=a.next.next
                return
            a=a.next
            
    def contains(self, key):
        index=key%len(self.set)
        a=self.set[index]
        while a.next:
            if a.next.key==key:
                return True
            a=a.next
        return False
       
