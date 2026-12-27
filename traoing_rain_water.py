class Solution(object):
    def trap(self, height):
        l,r=0,len(height)-1
        lmax,rmax,water=0,0,0
        while l<r:
            if height[l]<height[r]:
                lmax=max(lmax,height[l])
                water+=lmax-height[l]
                l+=1
            else:
                rmax=max(rmax,height[r])
                water+=rmax-height[r]
                r-=1
        return water 

        
            