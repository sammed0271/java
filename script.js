function calculateArithmetic() {
  const num1 = parseFloat(document.getElementById('num1').value);
  const num2 = parseFloat(document.getElementById('num2').value);
  const operation = document.getElementById('operation').value;
  const resultDisplay = document.getElementById('arithmeticResult');
  let result;
  if (isNaN(num1) || isNaN(num2)) {
    resultDisplay.textContent = 'Please enter valid numbers.';
    return;
  }
  switch (operation) {
    case 'add':
      result = num1 + num2;
      break;
    case 'subtract':
      result = num1 - num2;
      break;
    case 'multiply':
      result = num1 * num2;
      break;
    case 'divide':
      if (num2 === 0) {
        resultDisplay.textContent = 'Cannot divide by zero.';
        return;
      }
      result = num1 / num2;
      break;
  }
  resultDisplay.textContent = 'Result: ' + result;

}
function convertTemperature() {
  const temp = parseFloat(document.getElementById('celsius').value);
  const resultDisplay = document.getElementById('tempResult');
  let result;
  if (isNaN(temp)) {
    resultDisplay.textContent = 'Please enter a valid temperature.';
    return;
  }

  result = (temp * 9 / 5) + 32

  resultDisplay.textContent = `Result: ${result} °F`;
}
function convertCurrency() {
  const amount = parseFloat(document.getElementById('amount').value);
  const fromCurrency = (document.getElementById('currencyForm').value);
  const toCurrency = (document.getElementById('currencyTo').value);
  const resultDisplay = document.getElementById('currencyResult');
  let result;
  if (isNaN(amount)) {
    resultDisplay.textContent = 'Please enter a valid amount.';
    return;
  }
  const exchangeRates = {
    'USD': {
      'EUR': 0.93,
      'INR': 83.20,
      'USD': 1
    },
    'EUR': {
      'USD': 1.08,
      'INR': 89.50,
      'EUR': 1
    },
    'INR': {
      'USD': 0.012,
      'EUR': 0.011,
      'INR': 1
    }
  };
  if (exchangeRates[fromCurrency] && exchangeRates[fromCurrency][toCurrency]) {
    result = amount * exchangeRates[fromCurrency][toCurrency];
    resultDisplay.textContent = `Result: ${result} ${toCurrency}`;
  }
  else {
    resultDisplay.textContent = `Currency conversion not supported. ${toCurrency}`;
  }
}