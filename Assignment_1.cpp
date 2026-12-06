/*	Write a program in C++/JAVA to implement –
        a.	 Unipolar NRZ, Polar
        b.	NRZ, NRZ Inverted, Bipolar Encoding
        c.	 Manchester Encoding and Differential Manchester Encoding.

*/


#include <iostream>
#include <string>
using namespace std;

// Helper to draw the bit headers and vertical bit boundaries
void printBitHeader(const string& input)
{
    cout << "\nBit Index: |";
    for (size_t i = 0; i < input.length(); i++) {
        cout << "  B" << i << "   |";
    }
    cout << "\nData Bits: |";
    for (char b : input) {
        cout << "   " << b << "   |";
    }
    cout << "\n-----------+";
    for (size_t i = 0; i < input.length(); i++) {
        cout << "-------+";
    }
    cout << "\n";
}

// 1. Unipolar NRZ
void unipolarNRZ(string input)
{
    cout << "\n=== Unipolar NRZ Waveform ===";
    printBitHeader(input);
    string topRow = "       +1V |";
    string botRow = "        0V |";
    for (char bit : input) {
        if (bit == '1') {
            topRow += " ----- |";
            botRow += "       |";
        } else {
            topRow += "       |";
            botRow += " _____ |";
        }
    }
    cout << topRow << "\n" << botRow << "\n\n";
}

// 2. Polar NRZ-L
void polarNRZL(string input)
{
    cout << "\n=== Polar NRZ-L Waveform ===";
    printBitHeader(input);
    string topRow = "       +1V |";
    string botRow = "       -1V |";
    for (char bit : input) {
        if (bit == '0') { // Bit 0 = Positive Voltage (+1V)
            topRow += " ----- |";
            botRow += "       |";
        } else { // Bit 1 = Negative Voltage (-1V)
            topRow += "       |";
            botRow += " _____ |";
        }
    }
    cout << topRow << "\n" << botRow << "\n\n";
}

// 3. Bipolar AMI
void bipolarAMI(string input)
{
    cout << "\n=== Bipolar AMI Waveform ===";
    printBitHeader(input);
    string topRow = "       +1V |";
    string midRow = "        0V |";
    string botRow = "       -1V |";
    int last = -1;
    for (char bit : input) {
        if (bit == '0') {
            topRow += "       |";
            midRow += " ----- |";
            botRow += "       |";
        } else {
            last *= -1;
            if (last == 1) {
                topRow += " ----- |";
                midRow += "       |";
                botRow += "       |";
            } else {
                topRow += "       |";
                midRow += "       |";
                botRow += " _____ |";
            }
        }
    }
    cout << topRow << "\n" << midRow << "\n" << botRow << "\n\n";
}

// 4. Polar NRZ-I
void polarNRZI(string input)
{
    cout << "\n=== Polar NRZ-I Waveform ===";
    printBitHeader(input);
    string topRow = "       +1V |";
    string botRow = "       -1V |";
    bool level = true; // true = +1V, false = -1V
    for (char bit : input)
    {
        // Bit 1 -> Transition (invert level)
        if (bit == '1')
        {
            level = !level;
        }
        // Print current level
        if (level)
        {
            topRow += " ----- |";
            botRow += "       |";
        }
        else
        {
            topRow += "       |";
            botRow += " _____ |";
        }
    }
    cout << topRow << "\n" << botRow << "\n\n";
}

// 5. Manchester Encoding
void manchesterencoding(string input)
{
    cout << "\n=== Manchester Encoding Waveform ===";
    printBitHeader(input);
    string topRow = "      High |";
    string botRow = "       Low |";
    for (char bit : input) {
        if (bit == '1') { // Low to High transition
            topRow += "   |-- +";
            botRow += " --|   +";
        } else { // High to Low transition
            topRow += " --|   +";
            botRow += "   |-- +";
        }
    }
    cout << topRow << "\n" << botRow << "\n\n";
}

// 6. Differential Manchester Encoding
void diffmanchesterencoding(string input)
{
    cout << "\n=== Differential Manchester Encoding Waveform ===";
    printBitHeader(input);
    string topRow = "      High |";
    string botRow = "       Low |";
    bool currentLevel = true; // Initial reference state (High)
    for (char bit : input) {
        if (bit == '0') {
            currentLevel = !currentLevel; // Invert level at start of bit for '0'
        }
        if (currentLevel) { // High to Low mid-bit transition
            topRow += " --|   +";
            botRow += "   |-- +";
        } else { // Low to High mid-bit transition
            topRow += "   |-- +";
            botRow += " --|   +";
        }
        currentLevel = !currentLevel; // Prepare level state after mid-bit transition
    }
    cout << topRow << "\n" << botRow << "\n\n";
}

// 7. Function to display ALL waveforms sequentially
void displayAllWaveforms(string input) {
    unipolarNRZ(input);
    polarNRZL(input);
    bipolarAMI(input);
    polarNRZI(input);
    manchesterencoding(input);
    diffmanchesterencoding(input);
}

// Main Function
int main()
{
    int choice;
    string data;
    do {
        cout << "===========================\n";
        cout << "  Choose Encoding Scheme:\n";
        cout << "===========================\n";
        cout << "1. Unipolar NRZ\n";
        cout << "2. Polar NRZ-L\n";
        cout << "3. Bipolar AMI\n";
        cout << "4. Polar NRZ-I\n";
        cout << "5. Manchester Encoding\n";
        cout << "6. Differential Manchester Encoding\n";
        cout << "7. Display ALL Waveforms\n";
        cout << "8. Exit\n";
        cout << "Enter your choice (1-8): ";
        cin >> choice;

        if (choice >= 1 && choice <= 7) {
            cout << "Enter Binary Data: ";
            cin >> data;
        }

        switch (choice) {
            case 1:
                unipolarNRZ(data);
                break;
            case 2:
                polarNRZL(data);
                break;
            case 3:
                bipolarAMI(data);
                break;
            case 4:
                polarNRZI(data);
                break;
            case 5:
                manchesterencoding(data);
                break;
            case 6:
                diffmanchesterencoding(data);
                break;
            case 7:
                displayAllWaveforms(data);
                break;
            case 8:
                cout << "\nProgram Terminated.\n";
                break;
            default:
                cout << "\nInvalid Choice!\n";
        }
    } while (choice != 8);

    return 0;
}
