class Solution:
    def floodFill(self, image: List[List[int]], sr: int, sc: int, color: int) -> List[List[int]]:
        scolor = image[sr][sc]
        if scolor == color:
            return image
        m,n = len(image), len(image[0])

        self.dfs(image, sr, sc, m, n, scolor, color)
        return image

    def dfs(self, image, cr, cc, m, n, scolor, color) -> None:
        if cr <0 or cc < 0 or cr == m or cc == n or image[cr][cc] != scolor:
            return
        image[cr][cc] = color

        self.dfs(image, cr+1, cc, m, n, scolor, color)
        self.dfs(image, cr, cc+1, m, n, scolor, color)
        self.dfs(image, cr-1, cc, m, n, scolor, color)
        self.dfs(image, cr, cc-1, m, n, scolor, color)
        


        