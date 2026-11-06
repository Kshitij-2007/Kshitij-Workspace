// Problem: Find the peak element in a mountain array.

while(l < r) {

    int mid = l + (r - l) / 2;

    if(arr[mid] < arr[mid + 1]) {
        l = mid + 1;   // rising slope → go right
    }
    else {
        r = mid;       // falling slope → go left (including mid)
    }
}