document.getElementById('regForm').addEventListener('submit', function (event) {

    const rollNoInput = document.getElementById('roll_no');

    // Validate Roll Number
    if (isNaN(rollNoInput.value) || rollNoInput.value.trim() === '') {
        alert('Please enter a valid number for the Roll Number.');
        event.preventDefault();
        
    }

    // Validate Qualification
    const qualifications = document.querySelectorAll('input[name="qualification[]"]:checked');
    if (qualifications.length === 0) {
        alert('Please select at least one qualification.');
        event.preventDefault();
        document.querySelector('input[name="qualification[]"]').focus();
    return;
    }
});