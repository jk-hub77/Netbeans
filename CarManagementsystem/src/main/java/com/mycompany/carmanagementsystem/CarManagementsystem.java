/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.carmanagementsystem;

/**
 *
 * @author HP
 */
public class CarManagementsystem{
    

private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {
// Validation code here
// Get user input
String carNumber = txtCarNumber.getText().trim();
String carNoPlate = txtCarNoPlate.getText().trim();
String model = txtModel.getText().trim();
String capacity = txtCapacity.getText().trim();
String datePurchased = txtDatePurchased.getText().trim();
String insuranceStatus = txtInsuranceStatus.getText().trim();
String dateInsured = txtDateInsured.getText().trim();
String insuranceExpiry = txtInsuranceExpiryDate.getText().trim();
String availability = txtAvailability.getText().trim();
// Validate Car Number
if (carNumber.isEmpty()) {
JOptionPane.showMessageDialog(this, "Car Number field cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtCarNumber.requestFocus();
return;
} else if (!carNumber.matches("^[A-Z]{3}\\d{3}[A-Z]$")) {
JOptionPane.showMessageDialog(this, "Invalid Car Number format! Example: KAA123A", "Format Error", JOptionPane.ERROR_MESSAGE);
txtCarNumber.requestFocus();
return;
}
// Validate Car Plate
if (carNoPlate.isEmpty()) {
JOptionPane.showMessageDialog(this, "Car Plate field cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtCarNoPlate.requestFocus();
return;
}
// Validate Model
if (model.isEmpty()) {
JOptionPane.showMessageDialog(this, "Car Model field cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtModel.requestFocus();
return;
}
// Validate Capacity (numeric)
if (capacity.isEmpty()) {
JOptionPane.showMessageDialog(this, "Capacity field cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtCapacity.requestFocus();
return;
} else {
try {
Double.parseDouble(capacity);
} catch (NumberFormatException e) {
JOptionPane.showMessageDialog(this, "Capacity must be a numeric value.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtCapacity.requestFocus();
return;
}
}

// Validate Date Purchased
if (datePurchased.isEmpty()) {
JOptionPane.showMessageDialog(this, "Date Purchased cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtDatePurchased.requestFocus();
return;
}
// Validate Insurance Status
if (insuranceStatus.isEmpty()) {
JOptionPane.showMessageDialog(this, "Insurance Status cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtInsuranceStatus.requestFocus();
return;
}

// Validate Date Insured
if (dateInsured.isEmpty()) {
JOptionPane.showMessageDialog(this, "Date Insured cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtDateInsured.requestFocus();
return;
}
// Validate Insurance Expiry
if (insuranceExpiry.isEmpty()) {
JOptionPane.showMessageDialog(this, "Insurance Expiry Date cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtInsuranceExpiryDate.requestFocus();
return;
}
// Validate Availability
if (availability.isEmpty()) {
JOptionPane.showMessageDialog(this, "Availability cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
txtAvailability.requestFocus();
return;
}
// If all validations pass
JOptionPane.showMessageDialog(this, "All inputs are valid! Data submitted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
// TODO: proceed with saving or database operations here
}
} 