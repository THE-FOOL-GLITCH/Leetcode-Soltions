class Solution:
    def flipAndInvertImage(self, image: list[list[int]]) -> list[list[int]]:
        for i in range(len(image)):
            a = 0
            b = len(image[0])-1
            while a<b :
                temp = image[i][a]
                image[i][a] = image[i][b]
                image[i][b] = temp
                a+=1
                b-=1
        for i in range(len(image)):
            for j in range(len(image[i])):
                if image[i][j] == 0:
                    image[i][j] = 1
                else:
                    image[i][j] = 0
        return image                

            

