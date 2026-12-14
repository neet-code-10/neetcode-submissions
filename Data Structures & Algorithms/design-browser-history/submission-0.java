class BrowserHistory {
    private final PageVisit home;
    private PageVisit cur;

    public BrowserHistory(String homepage) {
        home = new PageVisit(homepage, null);
        cur = home;
    }
    
    public void visit(String url) {
        PageVisit visited = new PageVisit(url, cur);
        cur.next = visited;
        cur = visited;
    }
    
    public String back(int steps) {
        for(int i = 0; i < steps && cur != home; i++){
            cur = cur.prev;
        }
        return cur.url;
    }
    
    public String forward(int steps) {
        for(int i = 0; i < steps && cur.next != null; i++){
            cur = cur.next;
        }
        return cur.url;
    }
}

class PageVisit{
    private final String url;
    private PageVisit prev;
    private PageVisit next;

    public PageVisit(String url, PageVisit prev){
        this.url = url;
        this.prev = prev;
    }

}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */