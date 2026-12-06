//CRC Code


#include <iostream>
using namespace std;
string XOR(string a, string b) {
string result = "";
for (int i = 0; i < a.size(); i++) {
result += (a[i] == b[i]) ? '0' : '1';
}
return result;
}
string calculateCRC(string data, string divisor) {
string dividend = data + string(divisor.size() - 1, '0');
string rem = dividend.substr(0, divisor.size());
int index = divisor.size();
while (index < dividend.size()) {
if (rem[0] == '1') {
rem = XOR(rem, divisor);
}
rem = rem.substr(1);
rem += dividend[index];
index++;
}
if (rem[0] == '1') {
rem = XOR(rem, divisor);
}
rem = rem.substr(1);
return rem;
}
int main() {
string data, divisor;
cout << "Enter data: ";
cin >> data;
cout << "Enter divisor: ";
cin >> divisor;
// Generate CRC
string crc = calculateCRC(data, divisor);
cout << "\nCRC: " << crc << endl;
string codeword = data + crc;
cout << "Transmitted Codeword: " << codeword << endl;
// Wait for user to enter received codeword
string received;
cout << "\nEnter received CRC codeword: ";
cin >> received;
// Check received codeword
string remainder = calculateCRC(received, divisor);
cout << "Remainder: " << remainder << endl;
bool error = false;
for (char bit : remainder) {
if (bit == '1') {
error = true;
break;
}
}
if (error) {
cout << "Error detected in received data." << endl;
}
else {
cout << "No error detected. Data is correct." << endl;
}
return 0;
}
