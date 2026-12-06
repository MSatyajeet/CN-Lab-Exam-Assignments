//Hamming Reciever



#include <iostream>
using namespace std;
int main() {
int h[8];
cout << "Enter 7-bit Hamming code: ";
for (int i = 1; i <= 7; i++) {
cin >> h[i];
}
// Check parity bits
int s1 = h[1] ^ h[3] ^ h[5] ^ h[7];
int s2 = h[2] ^ h[3] ^ h[6] ^ h[7];
int s4 = h[4] ^ h[5] ^ h[6] ^ h[7];
// Syndrome gives error position
int errorBit = s1 + (s2 * 2) + (s4 * 4);
if (errorBit == 0) {
cout << "No error detected." << endl;
}
else {
cout << "Error detected." << endl;
cout << "Error is at bit position: "
<< errorBit << endl;
}
return 0;
}
