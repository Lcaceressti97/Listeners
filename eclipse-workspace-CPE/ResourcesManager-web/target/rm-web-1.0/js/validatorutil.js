function isAllowedKey(e) {

	var keyCodeArray = [ 46, // supr
	                     8, // delete
	                     9, // tab
	                     27, // escape
	                     13 // enter
	                     ];

	// Allow: backspace, delete, tab, escape, enter and .
	if ($.inArray(e.keyCode, keyCodeArray) !== -1 ||
			// Allow: Ctrl+A
			(e.keyCode == 65 && e.ctrlKey === true) ||
			// Allow: Ctrl+C
			(e.keyCode == 67 && e.ctrlKey === true) ||
			// Allow: Ctrl+X
			(e.keyCode == 88 && e.ctrlKey === true) ||
			// Allow: home, end, left, right
			(e.keyCode >= 35 && e.keyCode <= 39)) {
		// let it happen, don't do anything
		return true;
	}
}

$(document).ready(
		function() {

			$(".number").keydown(
					function(e) {

						if (isAllowedKey(e)) {
							// let it happen, don't do anything
							return;
						}

						// Ensure that it is a number and stop the keypress
						if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57))
								&& (e.keyCode < 96 || e.keyCode > 105)) {
							e.preventDefault();
						}
					});

			$(".decimal").keydown(
					function(e) {

						if (isAllowedKey(e)) {
							// let it happen, don't do anything
							return;
						}

						if (e.keyCode == 110 || e.keyCode == 190) {
							var endvalue = this.value + '.';

							// Ensure that it is a number and stop the keypress
							if (isNaN(endvalue)) {
								e.preventDefault();
							}
							// let it happen, don't do anything
							return;
						}

						// Ensure that it is a number and stop the keypress
						if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57))
								&& (e.keyCode < 96 || e.keyCode > 105)) {
							e.preventDefault();
						}
					});

		});