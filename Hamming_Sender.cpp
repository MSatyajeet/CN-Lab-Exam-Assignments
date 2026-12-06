//Hamming Sender



#include <iostream>
using namespace std;
int main() {
int h[8];
cout << "Enter 4 data bits: ";
int d1, d2, d3, d4;
cin >> d1 >> d2 >> d3 >> d4;
// Hamming (7,4) positions
// 1 2 3 4 5 6 7
// P1 P2 D1 P4 D2 D3 D4
h[3] = d1;
h[5] = d2;
h[6] = d3;
h[7] = d4;
// Calculate parity bits (Even parity)
h[1] = h[3] ^ h[5] ^ h[7]; // P1
h[2] = h[3] ^ h[6] ^ h[7]; // P2
h[4] = h[5] ^ h[6] ^ h[7]; // P4
cout << "Hamming Code: ";
for (int i = 1; i <= 7; i++) {
cout << h[i];
}
cout << endl;
return 0;
}
