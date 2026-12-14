class PageVisit:
    def __init__(self, url: str, prev):
        self.url = url
        self.prev = prev
        self.next = None

class BrowserHistory:

    def __init__(self, homepage: str):
        self.home = PageVisit(homepage, None)
        self.cur = self.home

    def visit(self, url: str) -> None:
        visited = PageVisit(url, self.cur)
        self.cur.next = visited
        self.cur = visited

    def back(self, steps: int) -> str:
        for _ in range(steps):
            if self.cur == self.home:
                break
            self.cur = self.cur.prev
        return self.cur.url

    def forward(self, steps: int) -> str:
        for _ in range(steps):
            if self.cur.next == None:
                break
            self.cur = self.cur.next
        return self.cur.url
        


# Your BrowserHistory object will be instantiated and called as such:
# obj = BrowserHistory(homepage)
# obj.visit(url)
# param_2 = obj.back(steps)
# param_3 = obj.forward(steps)