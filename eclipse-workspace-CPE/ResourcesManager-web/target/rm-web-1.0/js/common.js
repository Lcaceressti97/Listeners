function setFocus(idControl){
	if(document.getElementById(idControl)){
		document.getElementById(idControl).focus();
		document.getElementById(idControl).select();
	}
}

function setSection(idForm, idSection){
	document.getElementById(idForm +':activeSectionForm').value = idSection;
}

function handleAjaxRequest(xhr, status, args){
    var xmlDoc = xhr.responseXML;
    errorNodes = xmlDoc.getElementsByTagName('error-name');
    if (errorNodes.length == 0) return;
    errorName = errorNodes[0].childNodes[0].nodeValue;
    switch (errorName) {
        case 'class javax.faces.application.ViewExpiredException': 
            alert ('Session expired, redirecting to login page!');

            window.location.href = 'login.xhtml';
        break;
    }
}  

function numbersOnly(myfield, e, dec)
{
    var key;
    var keychar;

    if (window.event)
        key = window.event.keyCode;
    else if (e)
        key = e.which;
    else
        return true;
    keychar = String.fromCharCode(key);

    // control keys
    if ((key==null) || (key==0) || (key==8) ||
        (key==9) || (key==13) || (key==27) )
        return true;

    // numbers
    else if ((("0123456789").indexOf(keychar) > -1))
        return true;

    // decimal point jump
    else if (dec && (keychar == "."))
    {
        myfield.form.elements[dec].focus();
        return false;
    }
    else
        return false;
}
