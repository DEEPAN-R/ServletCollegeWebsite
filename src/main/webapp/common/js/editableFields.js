
  
    function enableEdit(sectionId) {
        const section = document.getElementById(sectionId);

     
        section.querySelectorAll('.editable').forEach(input => {
            input.setAttribute('data-original', input.value);
            input.removeAttribute('readonly');
            input.style.backgroundColor = '#fff';
        });

       
        section.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
            btn.style.display = 'inline';
        });

       
        const editButton = document.getElementById('edit-btn');
        if (editButton){
			editButton.style.display = 'none';
		} 
		bootstrap.Modal.getInstance(document.getElementById('editConfirmModal')).hide();
    }

    
    function cancelEdit(sectionId) {
        const section = document.getElementById(sectionId);

       
        section.querySelectorAll('.editable').forEach(input => {
            input.value = input.getAttribute('data-original');
            input.setAttribute('readonly', true);
            input.style.backgroundColor = '#f0f0f0';
        });

    
        section.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
            btn.style.display = 'none';
        });

       
        const editButton = document.getElementById('edit-btn');
        if (editButton){
			editButton.style.display = 'inline-block';
		} 
		bootstrap.Modal.getInstance(document.getElementById('cancelConfirmModal')).hide();
    }
	
	

	// Enable editing for a specific student row
	function enableRowEdit(rowId) {
	    const row = document.getElementById(rowId);


	    row.querySelectorAll('.editable').forEach(input => {
	        input.setAttribute('data-original', input.value);
	        input.removeAttribute('readonly');
	        input.style.backgroundColor = '#fff';
	    });


	    row.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
	        btn.style.display = 'inline';
	    });


	    const editButton = row.querySelector('.edit-btn');
	    if (editButton) {
	        editButton.style.display = 'none';
	    }
	}


	function cancelRowEdit(rowId) {
	    const row = document.getElementById(rowId);

	    
	    row.querySelectorAll('.editable').forEach(input => {
	        input.value = input.getAttribute('data-original');
	        input.setAttribute('readonly', true);
	        input.style.backgroundColor = '#f0f0f0';
	    });


	    row.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
	        btn.style.display = 'none';
	    });


	    const editButton = row.querySelector('.edit-btn');
	    if (editButton) {
	        editButton.style.display = 'inline-block';
	    }
	}
	
	

	function enableProfileEdit(sectionId) {
	    const section = document.getElementById(sectionId);

	    const modal = bootstrap.Modal.getInstance(document.getElementById('editConfirmModal'));
	    if (modal) modal.hide();

	    
	    section.querySelectorAll('.editable').forEach(input => {
	        const currentValue = input.value; 
	        input.setAttribute('data-original', currentValue); 
	        input.removeAttribute('readonly');
	        input.style.backgroundColor = '#fff';
			input.style.color = '#000000';
	        input.value = currentValue; 
	    });

	
	    section.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
	        btn.style.display = 'inline-block';
	    });

	   
	    const editButton = document.getElementById('edit-btn');
	    if (editButton) {
	        editButton.style.display = 'none';
	    }
	}

	function cancelProfileEdit(sectionId) {
	    const section = document.getElementById(sectionId);

	  
	    const modal = bootstrap.Modal.getInstance(document.getElementById('cancelConfirmModal'));
	    if (modal) modal.hide();

	    
	    section.querySelectorAll('.editable').forEach(input => {
	        input.value = input.getAttribute('data-original');
	        input.setAttribute('readonly', true);
	        input.style.background = 'rgba(255, 255, 255, 0.1)';
			input.style.color = '#eee';
			
	    });

	   
	    section.querySelectorAll('.save-btn, .cancel-btn').forEach(btn => {
	        btn.style.display = 'none';
	    });

	  
	    const editButton = document.getElementById('edit-btn');
	    if (editButton) {
	        editButton.style.display = 'inline-block';
	    }
	}

	
	document.addEventListener("DOMContentLoaded", () => {
	    const alertBox = document.querySelector('.alert-success');
	    if (alertBox) {
	        setTimeout(() => {
	            alertBox.classList.add('fade');
	            setTimeout(() => alertBox.remove(), 500); 
	        }, 5000);
	    }
	});
