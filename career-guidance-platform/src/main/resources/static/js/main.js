document.addEventListener('DOMContentLoaded', () => {
    // Basic form validation styles and micro-interactions
    const inputs = document.querySelectorAll('input[type="text"], input[type="email"], input[type="password"]');
    
    inputs.forEach(input => {
        // Add active state class when input has value
        const checkValue = () => {
            if (input.value.trim() !== '') {
                input.classList.add('has-value');
            } else {
                input.classList.remove('has-value');
            }
        };
        
        input.addEventListener('blur', checkValue);
        input.addEventListener('input', checkValue);
        // initial check
        checkValue();
    });

    // Intercept form submissions for buttons to show loading state
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            const submitBtn = this.querySelector('button[type="submit"]');
            if (submitBtn) {
                const originalText = submitBtn.innerText;
                submitBtn.innerHTML = '<span class="loading-spinner"></span> Processing...';
                submitBtn.style.opacity = '0.8';
                submitBtn.style.pointerEvents = 'none';
                
                // Set a timeout to revert if it doesn't navigate away quickly (e.g., validation failed)
                setTimeout(() => {
                    submitBtn.innerHTML = originalText;
                    submitBtn.style.opacity = '1';
                    submitBtn.style.pointerEvents = 'all';
                }, 3000);
            }
        });
    });
});
