#include <iostream>
#include <iomanip>

int main() {
    double valorCompra;
    std::cout << "Digite o valor da compra: R$ ";
    std::cin >> valorCompra;

    if (valorCompra >= 100.0) {
        std::cout << "Frete Grátis" << std::endl;
    } else {
        double total = valorCompra + 15.0;
        std::cout << "Valor total com frete: R$ " << std::fixed << std::setprecision(2) << total << std::endl;
    }

    return 0;
}