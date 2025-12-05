function _MaskAPI(){
	this.version = "0.4b";
	this.instances = 0;
	this.objects = {};
}
MaskAPI = new _MaskAPI();

function Mask(m, t){
	this.mask = m;
	this.type = (typeof t == "string") ? t : "string";
	this.error = [];
	this.errorCodes = [];
	this.value = "";
	this.strippedValue = "";
	this.allowPartial = false;
	this.id = MaskAPI.instances++;
	this.ref = "MaskAPI.objects['" + this.id + "']";
	MaskAPI.objects[this.id] = this;
}

// define the attach(oElement) function
Mask.prototype.attach = function (o){
	$addEvent(o, "onkeydown", "return " + this.ref + ".isAllowKeyPress(event, this);", true);
	$addEvent(o, "onkeyup", "return " + this.ref + ".getKeyPress(event, this);", true);
	$addEvent(o, "onblur", "this.value = " + this.ref + ".format(this.value);", true);
}

Mask.prototype.isAllowKeyPress = function (e, o){
	if( this.type != "string" ) return true;
	var xe = new qEvent(e);

	if( ((xe.keyCode > 47) && (o.value.length >= this.mask.length)) && !xe.ctrlKey ) return false;
	return true;
}

function getKeyPressFunc(e, o, _u){
	this.allowPartial = true;
	var xe = new qEvent(e);

//	var k = String.fromCharCode(xe.keyCode);

	if( (xe.keyCode > 47) || (_u == true) || (xe.keyCode == 8 || xe.keyCode == 46) ){
		var v = o.value, d;
		if( xe.keyCode == 8 || xe.keyCode == 46 ) d = true;
		else d = false

		if( this.type == "number" ) this.value = this.setNumber(v, d);
		else if( this.type == "date" ) this.value = this.setDateKeyPress(v, d);
		else this.value = this.setGeneric(v, d);

		o.value = this.value;
	}
	/* */

	this.allowPartial = false;
	return true;
}

Mask.prototype.getKeyPress = getKeyPressFunc;

Mask.prototype.format = function (s){
	if( this.type == "number" ) this.value = this.setNumber(s);
	else if( this.type == "date" ) this.value = this.setDate(s);
	else this.value = this.setGeneric(s);
	return this.value;
}

Mask.prototype.throwError = function (c, e, v){
	this.error[this.error.length] = e;
	this.errorCodes[this.errorCodes.length] = c;
	if( typeof v == "string" ) return v;
	return true;
}

Mask.prototype.setGeneric = function (_v, _d){
	var v = _v, m = this.mask;
	var r = "x#*", rt = [], nv = "", t, x, a = [], j=0, rx = {"x": "A-Za-z", "#": "0-9", "*": "A-Za-z0-9" };

	// strip out invalid characters
	v = v.replace(new RegExp("[^" + rx["*"] + "]", "gi"), "");
	if( (_d == true) && (v.length == this.strippedValue.length) ) v = v.substring(0, v.length-1);
	this.strippedValue = v;
	var b=[];
	for( var i=0; i < m.length; i++ ){
		// grab the current character
		x = m.charAt(i);
		// check to see if current character is a mask, escape commands are not a mask character
		t = (r.indexOf(x) > -1);
		// if the current character is an escape command, then grab the next character
		if( x == "!" ) x = m.charAt(i++);
		// build a regex to test against
		if( (t && !this.allowPartial) || (t && this.allowPartial && (rt.length < v.length)) ) rt[rt.length] = "[" + rx[x] + "]";
		// build mask definition table
		a[a.length] = { "chr": x, "mask": t };
	}

	var hasOneValidChar = false;
	// if the regex fails, return an error
	if( !this.allowPartial && !(new RegExp(rt.join(""))).test(v) ) return this.throwError(1, "The value \"" + _v + "\" must be in the format " + this.mask + ".", _v);
	// loop through the mask definition, and build the formatted string
	else if( (this.allowPartial && (v.length > 0)) || !this.allowPartial ){
		for( i=0; i < a.length; i++ ){
			if( a[i].mask ){
				while( v.length > 0 && !(new RegExp(rt[j])).test(v.charAt(j)) ) v = (v.length == 1) ? "" : v.substring(1);
				if( v.length > 0 ){
					nv += v.charAt(j);
					hasOneValidChar = true;
				}
				j++;
			} else nv += a[i].chr;
			if( this.allowPartial && (j > v.length) ) break;
		}
	}
	
	if( this.allowPartial && !hasOneValidChar ) nv = "";
	if( this.allowPartial ){
		if( nv.length < a.length ) this.nextValidChar = rx[a[nv.length].chr];
		else this.nextValidChar = null;
	}

	return nv;
}

/*Funcion que solo permite el ingreso de numeros*/
//onkeypress
function acceptOnlyNumbers(e){
	
	// MSIE hack
	if (window.event)
	{
		e = window.event;
	}
	
	var num = (document.all) ? e.keyCode : e.which;
	
	if(num>13 && !esDigito(num)){
		return false;
	}
}

/*Dado el codigo ASCII determina si es una letra*/
function esLetra(code){
	return (code>=65 && code<=90)
}

/*Dado el codigo ASCII determina si es un digito*/
function esDigito(code){
	return (code>=48 && code<=57)
}

//Tilde 186 -> Chrome, IE  59 -> Firefox
//Guion normal, bajo 189 Chrome, IE     109 -> Firefox
function esCaracterAlfanumericoPermitido(code){
	return (code==186 || code==189 || code==59 || code==192 || code==32 || code==109 || code==190 || code==188);
}

/*Dado un codigo determina se es un digito, letra o comandos permitido*/
function esCodigoTeclaValido(code){
	//Los codigos menores a 13 son Backspace, supr
	return (esLetra(code) || esDigito(code) || code<=13);
}

/*Funcion que solo permite el ingreso de numeros, letras y punto*/
function aceptarNumerosLetrasPunto(e){
 return ( (e.keyCode!=0 ? e.keyCode==46 : e.which==46) || onlyLettersAndNumbers(e) );
}


/*Acepta solo letras*/
function aceptarSoloLetras(e){
	
	tecla = (document.all) ? e.keyCode : e.which;
		
	if ((tecla>64 && tecla < 91) || (tecla > 96 && tecla < 123) || (tecla==8) || (tecla==46) || (tecla==0)){
		return true;
	}
	
	return false;
}


function aceptarSoloDecimales(e){
    tecla = (document.all) ? e.keyCode : e.which;

    //Tecla de retroceso para borrar, siempre la permite
    if (tecla==8){
        return true;
    }
        
    // Patron de entrada, en este caso solo acepta numeros
    patron =/[0-9]+(\.[0-9][0-9]?)?/;
    tecla_final = String.fromCharCode(tecla);
    return patron.test(tecla_final);
}


function aceptarSoloNumeros(e){
    tecla = (document.all) ? e.keyCode : e.which;

    //Tecla de retroceso para borrar, siempre la permite
    if (tecla==8){
        return true;
    }
        
    // Patron de entrada, en este caso solo acepta numeros
    patron =/[0-9]/;
    tecla_final = String.fromCharCode(tecla);
    return patron.test(tecla_final);
}



/*Funcion que solo permite el ingreso de numero o letras*/
function aceptarSoloNumerosLetras(e)
{
	if(!e) e = window.event;
 	
	var code;
 	if(e.keyCode!=0) {
    	//DOM
		code = e.keyCode;
		
		if(!esCodigoTeclaValido(code)){
			return false;
		}
				
  	}else if(e.charCode!=0) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;

		if(!esCodigoTeclaValido(code)){
			return false;
		}
		
  	} else if(e.which!=0) {
    	//NS 4 compatible
    	code = e.which;

		if(!esCodigoTeclaValido(code)){
			return false;
		}
  	}
}

function formatearNumeroConDecimales(input, e, cantidadEnteros, cantidadDecimales, aceptaNegativos){
	var formato = '####,';
	var hayComa = false;
	var inputValido = '';
	var posComa = 0;	// variable que valida que la posicion de la ,(coma) no sea mayor al numero de enteros
	
	for(i=0; i<cantidadDecimales; i++){
		formato = formato + '0';
	}
	for(i = 0; i < input.value.length; i++){
		if(input.value[i] == ','){
			hayComa = true;
			posComa = i;
		}
	}
		
	for(i = 0; i < input.value.length; i++){
		
		//validacion para la entrada de comas sin datos negativos
		//si en algun momento se intenta ingresar mas enteros de los permitidos se elimina el numero demas ingresado
		if(aceptaNegativos == false && hayComa == true && posComa == cantidadEnteros+1 && i < cantidadEnteros+cantidadDecimales+1 && i != posComa-1){
			inputValido = inputValido + input.value[i];
			
		//validacion para la entrada de comas con datos negativos
		//si en algun momento se intenta ingresar mas enteros de los permitidos se elimina el numero demas ingresado		
		}else if(aceptaNegativos == true && hayComa == true && posComa == cantidadEnteros+2 && i < cantidadEnteros+cantidadDecimales+1 && i != posComa-1){
			inputValido = inputValido + input.value[i];	
		
		//validacion para la entrada de datos negativos si hay ,(coma) se valida que se pueda ingresar hasta el maximo tamaño del inputText
		}else if(aceptaNegativos == true && hayComa == true && posComa != cantidadEnteros+2 && i < cantidadEnteros+cantidadDecimales+3 && i!= posComa-1){
			inputValido = inputValido + input.value[i];
		
		}else if(aceptaNegativos == true && hayComa == true && posComa != cantidadEnteros+1 && i < cantidadEnteros+cantidadDecimales+2 && i != posComa-1){
			inputValido = inputValido + input.value[i]; 
			
		//validacion para la entrada de comas sin datos negativos
		}else if(aceptaNegativos == false && hayComa == true && posComa != cantidadEnteros+1 && i < cantidadEnteros+cantidadDecimales+1){
			inputValido = inputValido + input.value[i];
			
		// validacion para la entrada de datos negativos si no hay ,(comas) que solo se pueda ingresar hasta el maximo tamaño del entero
		}else if(aceptaNegativos == true && input.value[0] == '-' && i < cantidadEnteros+1){
			inputValido = inputValido + input.value[i];
				
		//validacion para la entrada de datos negativos hasta el maximo tamaño del entero
		}else if(aceptaNegativos == true && input.value[0] != '-' && i < cantidadEnteros){
			inputValido = inputValido + input.value[i];
					
		// si no hay negativos que solo se pueda ingresar hasta el maximo tamaño del entero
		}else if(aceptaNegativos == false && i < cantidadEnteros){	
			inputValido = inputValido + input.value[i];
		}
	}
		
	input.value = inputValido;
	formatearNumero(input, formato, e, cantidadDecimales, aceptaNegativos);	
}

function formatearNumeroSinPunto(input, e, aceptaNegativos){
	formatearNumero(input, '####', e, 0, aceptaNegativos);
}

//Entero -> onkeyup="formatInput(this,'#.###', event)"
//Para el evento onkeyup
function formatearNumeroConSeparadorMiles(input, e, aceptaNegativos){
	formatearNumero(input, '#.###', e, 0, aceptaNegativos);
}

//Decimal -> onkeyup="formatInput(this,'#.###,00', event)"
//BigDecimal -> onkeyup="formatInput(this,'#.###,00', event)"
//Para el evento onkeyup
function formatearValorMonetarioConDecimales(input, e, cantidadEnteros, cantidadDecimales, aceptaNegativos){
	
	var formato = '####,##';
	
	for(i=0; i<cantidadDecimales; i++){
		formato = formato + '0';
	}
	
	var inputValido = '';
	var hayComa = false;	//variable para validar la entrad al formateo de numeros cuando hay ,(coma)
	var hayPunto = false; 	//variable para validar la entrada al formateo de numeros cuando hay .(punto)
							
	var cont = 0;		// variable para contar el numero de .(puntos) en un numero
	var contar = 0; 	// variable para contar el numero de digitos en un numero
	var posComa = 0;	// variable que valida que la posicion de la ,(coma) no sea mayor al numero de enteros
	var contadorGuiones = 0;
	
	
	for(i = 0; i < input.value.length; i++){
		// verificamos is hay ,(comas)
		if(input.value[i] == ','){
			hayComa = true;
			posComa = i;
		}
	}
	
	for(i = 0; i < input.value.length; i++){
		//verificamos si hay .(puntos)
		if(input.value[i] == '.' || input.value[i]== '-'){
			cont++;
		}else{
			contar++;
		}	
	}
	
	if (cont == 2 && contar%2 != 0 || hayComa == true){
		// si el contador de puntos es 2 y el mod de los digitos es 0 (o sea es par)no se formatea mas el numero
		// o si ya se encontro una ,(coma) tampoco se formatea mas el numero (esto solo aplica para la parte entera)
		hayPunto = true;
	}
	
	for(i = 0; i < input.value.length; i++){
		
		//validamos el numero como tal, si hay coma, si es negativo o si ya esta formateado el numero
		//se valida que se pueda ingresar hasta el maximo tamaño del inputText
		if(aceptaNegativos == true && hayComa == true && hayPunto == true && posComa != cantidadEnteros+cont+1 && i < cantidadEnteros+cont+cantidadDecimales+cont+1){
			inputValido = inputValido + input.value[i];
			
		//validamos el numero como tal, si no es negativo, si hay coma o si ya esta formateado el numero
		//se valida que se pueda ingresar hasta el maximo tamaño del inputText
		}else if(aceptaNegativos == false && hayComa == true && hayPunto == true && posComa != cantidadEnteros+cont+1 && i < cantidadEnteros+cont+cantidadDecimales+cont+1){
			inputValido = inputValido + input.value[i];
			
		//validamos el numero como tal, si hay coma, si no es negativo o si ya esta formateado el numero
		//se valida que se pueda ingresar hasta el maximo tamaño del inputText
		// si se intenta ingresar mas enteros de los permitidos se elimina la entrada demas
		}else if(aceptaNegativos == false && hayComa == true && hayPunto == true && posComa == cantidadEnteros+cont+1 && i < cantidadEnteros+cont+cantidadDecimales+cont && i != posComa-1){
			inputValido = inputValido + input.value[i];
			
		//validamos el numero como tal, si hay coma, si es negativo o si ya esta formateado el numero
		//se valida que se pueda ingresar hasta el maximo tamaño del inputText
		// si se intenta ingresar mas enteros de los permitidos se elimina la entrada demas
		}else if(aceptaNegativos == true && hayComa == true && hayPunto == true && posComa == cantidadEnteros+cont+1 && i < cantidadEnteros+cont+cantidadDecimales+cont && i != posComa-1){
			inputValido = inputValido + input.value[i];
			
		// si es negativo, si no hay ,(comas) que solo se pueda ingresar hasta el maximo tamaño del entero
		}else if(aceptaNegativos == true && hayComa == false && hayPunto == true && i < cantidadEnteros+cont+1){
			inputValido = inputValido + input.value[i];
			
		// si no es negativo si no hay ,(comas) que solo se pueda ingresar hasta el maximo tamaño del entero		
		}else if(aceptaNegativos == false && hayComa == false && hayPunto == true && i < cantidadEnteros+cont){
			inputValido = inputValido + input.value[i];	
		
		// si es negativo si no hay ,(comas) ni .(puntos) se valida que el maximo de digitos sea el maximo tamaño del entero(tecla presionada)		
		}else if(aceptaNegativos == true && hayPunto == false && i < cantidadEnteros+cont+1){
			inputValido = inputValido + input.value[i];			
			
		// si no es negativo si no hay ,(comas) ni .(puntos) se valida que el maximo de digitos sea el maximo tamaño del entero(tecla presionada)		
		}else if(aceptaNegativos == false && hayPunto == false && i < cantidadEnteros+cont){
			inputValido = inputValido + input.value[i];			
		}		
	}
	
	input.value = inputValido;
		
	if(hayComa == true){
		
		//se formatea cuando hay coma
		formatearNumero(input, formato, e, cantidadDecimales, aceptaNegativos);
		
	}else if(hayPunto == false){
		//se formatea cuando no hay puntos, o hay 1 punto o el numero de digitos es impar
		formatearNumero(input, '####', e, cantidadDecimales, aceptaNegativos);		
	}
}

//Para el evento onkeyup
function formatearNumero(input, inputMask, e, cantidadDecimales, aceptaNegativos)
{
	if(!e) e = window.event;
 	
 	var code;
 	if( typeof( e.keyCode ) == 'number'  ) {
    	//DOM
    	code = e.keyCode;
  	} else if( typeof( e.which ) == 'number' ) {
    	//NS 4 compatible
    	code = e.which;
  	} else if( typeof( e.charCode ) == 'number'  ) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;
  	} else {
    	//total failure, we have no way of obtaining the key code
    	return;
  	}
  	if(code < 48 && code != 32 && code != 8 && code != 27) return;
  	
  	var cadenaPermitida = '';
  	
  	//Se revisa si se aceptan negativos
  	var valor = input.value;
  	valor = valor.indexOf('-')==0 ? (aceptaNegativos ? valor : valor.substring(1)) : valor;
  	cadenaPermitida = (valor.indexOf('-')==0 && aceptaNegativos) ? '-' : '';
  	input.value = valor;		
  			
  	if(inputMask.indexOf('####')!=-1){
  		
  		var cadena = input.value;
  		var patronCN = /(^[\d])/;
  		
  		//Si la mascara acepta decimales se cuenta cuantos lleva
  		if(inputMask.indexOf(',')!=-1){
  		    
  			var numeroComas = 0;
  			for(i=0; i<cadena.length; i++){
  				var caracter = cadena[i];
  				
  				//Si el valor es un numero o si es la coma pero no en la primera posicion
  				if(patronCN.test(caracter)){
  					cadenaPermitida = cadenaPermitida + caracter;
  				}else if(i>0 && caracter==',' && numeroComas < 1){
  					cadenaPermitida = cadenaPermitida + caracter;
  					numeroComas++;
  				}
  			}
  		
  			//Se hace el substring desde la coma hasta el maximo de decimales aceptado
  			var posicion = cadenaPermitida.indexOf(',');
  			
  			//Si hay coma
  			if(posicion!=-1){
  				cadenaPermitida = cadenaPermitida.substring(0,(posicion+1+cantidadDecimales));
  			}else{
  				if(aceptaNegativos){
  					if(cadenaPermitida.indexOf('-')!=-1){  						
  						cadenaPermitida = cadenaPermitida.substring(0,(input.maxLength-(cantidadDecimales+1)));
  					} else{
  						cadenaPermitida = cadenaPermitida.substring(0,(input.maxLength-(cantidadDecimales+2)));
  					}
  				}
  				else{
  					cadenaPermitida = cadenaPermitida.substring(0,(input.maxLength-(cantidadDecimales+1)));
  				}
  			}
  			
  			
  		}else{
  			//Si la mascara solo acepta numeros sin decimales y sin separador de miles
  			for(i=0; i<cadena.length; i++){
  				var caracter = cadena[i];
  				
  				if(patronCN.test(caracter)){
  					cadenaPermitida = cadenaPermitida + caracter;
  				}
  			}
  		}
  	  	
  	  	input.value = cadenaPermitida;
  		
  	}else{
  		
  		var cantidadSeparadores = 0;
  		
  		if(input.maxLength!=-1){
  			for(i=0; i<input.value.length; i++){
  				if(input.value[i] == '.' || input.value[i] == ','){
  					cantidadSeparadores++;
  				}
  			}
  		}
  		
  		var valorIngresado='';
  		
  		for(i=0; i<input.value.length; i++){
  			if(input.value[i]!='.'){
  				if(inputMask=='#.###' && input.value[i]!=','){
  					valorIngresado = valorIngresado + input.value[i];
  				}else if(inputMask!='#.###'){
  					//Se elimina la coma si viene de primero
  					if(i>0 || input.value[i]!=','){
  						valorIngresado = valorIngresado + input.value[i];
  					}
  				}
  			}
  		}
  		
  		if(valorIngresado.length<=(input.maxLength-cantidadSeparadores) || input.maxLength==-1){
  			input.value = valorIngresado;
  		}else{
  			input.value = valorIngresado.substring(0,(input.maxLength-cantidadSeparadores)+(input.maxLength>6 ? 1 : 0));
  		}

  		this.mask = inputMask;
  		this.allowPartial = true;
  		this.strippedValue = "";
  		input.value = formatNumber(input.value, false);
  	}
}

//Date -> formatDateInput(this,'dd/mm/yyyy', event)
//Para el evento onkeyup
function formatearFecha(input, e){
	
	var inputFecha = '';			// Variable para formateo de fecha
	var inputHora = '';				// Variable para formateo de horas
	var inputNotaciones = '';		// Variable para formateo de meridiano(AM - PM)
	var cont = 0;					// Variable para validar formateo de fecha
	var hayPuntos = false;			// Variable para validar formateo de Horas
	
	for(i = 0; i < input.value.length;  i++){
		if(i<=9){ 											// Se asigna a cada variable su respectivo
			inputFecha = inputFecha + input.value[i];		//valor deacuerdo al input 
		}else if(i>=10 && i<=15){							
			inputHora = inputHora + input.value[i];
		}else if(i>=16&& i<=18){
			inputNotaciones = inputNotaciones + input.value[i];
		}
	}
	input.value = inputFecha + inputHora + inputNotaciones;
	
	
	for(i = 0; i < input.value.length;  i++){ 				//Buscamos si ya se formateoa la hora con los :
		if(input.value [i] == ':'){
			hayPuntos = true;
		}
	}
	var key = keyChek(e);
	
	if(input.value.length >=19 && key != null){
		//Verificamos que se halla ingresado el maximo de la cadena para formatear la notacion
		
		input.value = inputNotaciones;
		inputNotaciones = '';
		
		for(i = 0; i < input.value.length;  i++){		//Elmininamos los espacios
			if(input.value[i] != ' '){
				inputNotaciones = inputNotaciones + input.value[i];
			}
		}
		input.value = inputNotaciones.toUpperCase();		//Convertimos a mayusculas para las validaciones
		
		//Validamos la entrada de datos del valor de meridianos AM y PM
		
		if(input.value.length <= 2){
			i=0;
			if(input.value[i] == 'A' && input.value[i+1] == 'M'){
				inputNotaciones = 'A'+'M';
			}else if (input.value[i] == 'P' && input.value[i+1] == 'M'){
				inputNotaciones = 'P'+'M';
			}else {
				inputNotaciones = 'A'+'M';
			}
			inputHora = inputHora + ' '
		}
		
	// Validamos el formato de la hora	
	}else if(input.value.length >=15 && input.value.length <=19 && hayPuntos == false && key != null){
		
		inputFecha = inputFecha + ' ';
		input.value = inputHora;
		inputHora = formatearHora(input, e);
	}
	
	input.value = inputFecha + inputHora + inputNotaciones;
	for(i = 0; i < input.value.length;  i++){
		if(i == 10 && input.value[i] != ' '){
			input.value = inputFecha + ' '+ inputHora + inputNotaciones;
		}
		if(i == 16 && input.value[i] != ' '){
			input.value = inputFecha + inputHora + ' ' + inputNotaciones;
		}
	}
	
	for(i = 0; i <= input.value.length;  i++){
		if(input.value[i] == '/'){
			cont++;
		}
	}	
	if(cont < 2){
		formatearFechaIngresada(input, 'yyyy/mm/dd', e);
	}else {
		input.value = inputFecha + inputHora + inputNotaciones;  	
	}		
}

function keyChek(e){
	
	var keyID = e.keyCode;
	var key = "";
	
	switch(keyID){
		case 8:
			document.Form1.KeyName.value = "Delete";
    		key = document.Form1.KeyName.value;
    		break;
    	case 37:
    		document.Form1.KeyName.value = "Arrow Left";
    		key = document.Form1.KeyName.value;
    		break;
    	case 39:
    	  	document.Form1.KeyName.value = "Arrow Right";
    	  	key = document.Form1.KeyName.value;
    	  	break;
	}
	return key;
}

function formatearHora(input, e){
	
	var inputValido = ''; 			//Variable de la entrada de datos valido
	var inputHoras = '';			//Variable de Hora
	var inputMinutos = '';			//Variable de minutos
	var inputHora = input.value;	//Variable Total de hora(horas y minutos)
	var numeroValido = false;		//Validacion para numeros validos
	
	//Se eliminan los espacios y los puntos(:)
	for(i = 0; i < input.value.length;  i++){
		if(input.value[i] != ':' && input.value[i] != ' '){
			inputValido = inputValido + input.value[i];
		}
	}
	input.value = inputValido;
	
	numeroValido = esNumero(inputValido);		//Se comprueba si es un numero
	
	//Se hace la validacion se formatea el numero y se le agregan las horas y minutos
	if(input.value.length == 4 && numeroValido == true){
		for(i = 0; i < input.value.length;  i++){
			if(i<2 && i < input.value.length){
				inputHoras = inputHoras + input.value[i];
			}else if(i>=2){
				inputMinutos = inputMinutos + input.value[i];
			}
		}	
		inputHora = inputHoras + ':' + inputMinutos;
	}
	
	//Si no fue un numero o el tamaño era mayor al esperado se envia una hora por defecto en 00:00
	else{	
		inputHora = '00:00' 
	}
	
	return inputHora;
}

function esNumero(expression){
	//Funcion para determinar si es un numero, retorna un boolean
    return (String(expression).search(/^\d+$/) != -1);
}


//Para el evento onkeyup
function formatearFechaIngresada(input, inputMask, e)
{
	if(!e) e = window.event;
 	
 	var code;	
 	
 	if( typeof( e.keyCode ) == 'number'  ) {
    	//DOM
    	code = e.keyCode;
  	} else if( typeof( e.which ) == 'number' ) {
    	//NS 4 compatible
    	code = e.which;
  	} else if( typeof( e.charCode ) == 'number'  ) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;
  	} else {
    	//total failure, we have no way of obtaining the key code
    	return;
  	}
  	if(code < 48 && code != 32 && code != 27) return;
	this.mask = inputMask;
	this.allowPartial = true;
	this.strippedValue = "";
	input.value = formatDate(input.value);
	
	var posicion = (el.selectionStart == input.value.length) ? input.value.length : obtenerPosicion(input);
	
	if(input.value.length >= inputMask.length) {
		posicion = inputMask.length;
	}
	
	establecerPosicion(input, posicion);
}

function obtenerPosicion(el) {  
	if (el.selectionStart) {  
		return el.selectionStart;  
	} else if (document.selection) {  
	  el.focus();  
	  var r = document.selection.createRange();  
	  
	  if (r == null) {  
		  return 0;  
	  }  
	  
	  var re = el.createTextRange();
	  var rc = re.duplicate();  
	
	  re.moveToBookmark(r.getBookmark());  
	  rc.setEndPoint('EndToStart', re);  
	
	  return rc.text.length;  
  	}	 
  
	return 0;  
}

function establecerPosicion(elem, caretPos) {
    if(elem != null) {
        if(elem.createTextRange) {
            var range = elem.createTextRange();
            range.move('character', caretPos);
            range.select();
        }
        else {
            if(elem.selectionStart) {
                elem.focus();
                elem.setSelectionRange(caretPos, caretPos);
            }
            else
                elem.focus();
        }
    }
}

function acceptAlphanumericCharactersVariables(input, e){
if(!e) e = window.event;
 	
 	var code;
 	if( typeof( e.keyCode ) == 'number'  ) {
    	//DOM
    	code = e.keyCode;
  	} else if( typeof( e.which ) == 'number' ) {
    	//NS 4 compatible
    	code = e.which;
  	} else if( typeof( e.charCode ) == 'number'  ) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;
  	} else {
    	//total failure, we have no way of obtaining the key code
    	return;
  	}
  	if(code < 48 && code != 32 && code != 8 && code != 27 && code != 46) return;
  	
  	posicionCursor = obtenerPosicion(input);  	
  	var cadena = input.value;
  	var cadenaPermitida = '';
  	
  	for(i=0; i<cadena.length; i++){
  		var caracter = cadena[i];
  		
  		if(i==0 && esPrimerCaracterValidoVariables(caracter) && caracter!='-' && caracter!='_' && caracter!=',' && caracter!='.' && caracter!=' '){
  			cadenaPermitida = cadenaPermitida + caracter; 
  		}else if(i!=0 && esCaracterAlfanumericoValidoVariables(caracter)){
  			cadenaPermitida = cadenaPermitida + caracter;
  		}
  		
  	}
  	var caracteresParaEliminar = 0;
  	for(j=0;j<cadenaPermitida.length;j++){
  		if(!isNaN(cadenaPermitida[caracteresParaEliminar])){
  			caracteresParaEliminar++;
  		}
  	}	
  	if(caracteresParaEliminar > 0){
  		cadenaPermitida = cadenaPermitida.substring(caracteresParaEliminar);
  	}
 	
  	input.value = cadenaPermitida;
  	establecerPosicion(input, posicionCursor);
}

function acceptAlphanumericCharacters(input, e){
	if(!e) e = window.event;
 	
 	var code;
 	if( typeof( e.keyCode ) == 'number'  ) {
    	//DOM
    	code = e.keyCode;
  	} else if( typeof( e.which ) == 'number' ) {
    	//NS 4 compatible
    	code = e.which;
  	} else if( typeof( e.charCode ) == 'number'  ) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;
  	} else {
    	//total failure, we have no way of obtaining the key code
    	return;
  	}
  	if(code < 48 && code != 32 && code != 8 && code != 27) return;
  	
  	var cadena = input.value;
  	var cadenaPermitida = '';
  	
  	for(i=0; i<cadena.length; i++){
  		var caracter = cadena[i];
  		
  		if(i==0 && esPrimerCaracterAlfanumericoValido(caracter) && caracter!='-' && caracter!='_' && caracter!=',' && caracter!='.' && caracter!=' '){
  			cadenaPermitida = cadenaPermitida + caracter; 
  		}else if(i!=0 && esCaracterAlfanumericoValido(caracter)){
  			cadenaPermitida = cadenaPermitida + caracter;
  		}
  	}
  	
  	input.value = cadenaPermitida;
}

function acceptAlphanumericCharactersSinTilde(input, e){
	if(!e) e = window.event;
 	
 	var code;
 	if( typeof( e.keyCode ) == 'number'  ) {
    	//DOM
    	code = e.keyCode;
  	} else if( typeof( e.which ) == 'number' ) {
    	//NS 4 compatible
    	code = e.which;
  	} else if( typeof( e.charCode ) == 'number'  ) {
	    //also NS 6+, Mozilla 0.9+
    	code = e.charCode;
  	} else {
    	//total failure, we have no way of obtaining the key code
    	return;
  	}
  	if(code < 48 && code != 32 && code != 8 && code != 27) return;
  	
  	var cadena = input.value;
  	var cadenaPermitida = '';
  	
  	for(i=0; i<cadena.length; i++){
  		var caracter = cadena[i];
  		
  		if(!esCaracterConTilde(caracter)){
  			if(i==0 && esPrimerCaracterAlfanumericoValido(caracter) && caracter!='-' && caracter!='_' && caracter!=',' && caracter!='.' && caracter!=' '){
  	  			cadenaPermitida = cadenaPermitida + caracter;
  	  		}else if(i!=0 && esCaracterAlfanumericoValido(caracter)){
  	  			cadenaPermitida = cadenaPermitida + caracter;
  	  		}
  		}
  	}
  	
  	input.value = cadenaPermitida;
}

function esCaracterConTilde(caracter){
	if('\u00c1'==caracter || '\u00e1'==caracter || '\u00C9'==caracter || '\u00E9'==caracter || '\u00CD'==caracter || '\u00ED'==caracter ||
			'\u00D3'==caracter || '\u00F3'==caracter || '\u00DA'==caracter || '\u00FA'==caracter || '\u00D1'==caracter || '\u00F1'==caracter){
		return true;
	}else{
		return false;
	}
}

function acceptAlphanumericCharactersAreaTexto(input, e, maximoCaracteres){
	
	if(input.value.length > maximoCaracteres) {
        input.value = input.value.substring(0, maximoCaracteres);
    }
	
	acceptAlphanumericCharacters(input, e);
}

/**
 * Evita incluir numeros al inicio de un nombre en cajas de texto
 */
function validarPrimerCaracterVariables(input,e){
	var cadena = input.value;
	if(cadena.length==0){
		tecla = (document.all) ? e.keyCode : e.which;
		if ((tecla>64 && tecla < 91) || (tecla > 96 && tecla < 123) || (tecla==8) || (tecla==46)){
			return true;
		}else{
			return false;
		}
	}else{
		return true
	}
}

function validarNombreVariable(input){
  	var cadenaPermitida = input.value;
  	var caracteresParaEliminar = 0;
  	
  	for(j=0;j<cadenaPermitida.length;j++){
  		if(!isNaN(cadenaPermitida[caracteresParaEliminar])){
  			caracteresParaEliminar++;
  		}
  	}	
  	if(caracteresParaEliminar > 0){
  		cadenaPermitida = cadenaPermitida.substring(caracteresParaEliminar);
  	}
 	
  	input.value = cadenaPermitida;
}

function esPrimerCaracterValidoVariables(caracter){
	
	//Se construye la expresion regular para caracteres alfanumericos
	var patronPC = /(^[\w])/;
	
	//Se construye la expresion regular para que no acepte digitos
	var patronPCDigitos = /(^[\D])/;
	
	//Si es un caracter alfanumerico
	if(patronPC.test(caracter)){
		//Si no es un digito
		if(patronPCDigitos.test(caracter)){
			return true;
		}
	//Si es un caracter especial con tilde
	}else{
		if('\u00c1'==caracter || '\u00e1'==caracter || '\u00C9'==caracter || '\u00E9'==caracter || '\u00CD'==caracter || '\u00ED'==caracter ||
				'\u00D3'==caracter || '\u00F3'==caracter || '\u00DA'==caracter || '\u00FA'==caracter || '\u00D1'==caracter || '\u00F1'==caracter){
			return false;
		//Si no es ninguna de las ateriores retorne falso
		}else{
			return false;
		}
	}
}

function esPrimerCaracterAlfanumericoValido(caracter){
	
	var patronPC = /(^[\w\�\�\�\�\�\�\�\�\�\�\�\�])/;
	
	if(patronPC.test(caracter)){
		return true;
	}else{
		if('\u00c1'==caracter || '\u00e1'==caracter || '\u00C9'==caracter || '\u00E9'==caracter || '\u00CD'==caracter || '\u00ED'==caracter ||
				'\u00D3'==caracter || '\u00F3'==caracter || '\u00DA'==caracter || '\u00FA'==caracter || '\u00D1'==caracter || '\u00F1'==caracter){
			return true;
		}else{
			return false;
		}
	}
}

function esCaracterAlfanumericoValido(caracter){
	
	var patronDC = /([\w\�\�\�\�\�\�\�\�\�\�\�\�\s\-\_\.\,])$/;
	
	if(patronDC.test(caracter)){
		return true;
	}else{
		if('\u00c1'==caracter || '\u00e1'==caracter || '\u00C9'==caracter || '\u00E9'==caracter || '\u00CD'==caracter || '\u00ED'==caracter ||
				'\u00D3'==caracter || '\u00F3'==caracter || '\u00DA'==caracter || '\u00FA'==caracter || '\u00D1'==caracter || '\u00F1'==caracter){
			return true;
		}else{
			return false;
		}
	}
}

function esCaracterAlfanumericoValidoVariables(caracter){
	
	var patronDC = /([\w])$/;
	
	if(patronDC.test(caracter)){
		return true;
	}else{
		if('\u00c1'==caracter || '\u00e1'==caracter || '\u00C9'==caracter || '\u00E9'==caracter || '\u00CD'==caracter || '\u00ED'==caracter ||
				'\u00D3'==caracter || '\u00F3'==caracter || '\u00DA'==caracter || '\u00FA'==caracter || '\u00D1'==caracter || '\u00F1'==caracter){
			return false;
		}else{
			return false;
		}
	}
}

function formatNumber(_v, _d){
	var v = String(_v).replace(/[^\d-,]*/gi, ""), m = this.mask;
	// make sure there's only one decimal point
	v = v.replace(/\,/, "d").replace(/\,/g, "").replace(/d/, ",");
	// check to see if an invalid mask operation has been entered
	if( !/^[\$]?((\$?[\+-]?([0#]{1,3}.)?[0#]*(\.[0#]*)?)|([\+-]?\([\+-]?([0#]{1,3}.)?[0#]*(\,[0#]*)?\)))$/.test(m) )
	{
		//alert("error");
		//return this.throwError(1, "An invalid mask was specified for the \nMask constructor.", _v);
	}
	
	if( (_d == true) && (v.length == this.strippedValue.length) ) v = v.substring(0, v.length-1);

	if( this.allowPartial && (v.replace(/[^0-9]/, "").length == 0) ) return v;
	
	this.strippedValue = v;

	if( v.length == 0 ) v = NaN;
	var vn = v.replace(/\,/g, ".");
	
	// if no mask, stop processing
	if( m.length == 0 ) return v;

	// get the value before the decimal point
	var vi = String(this.abs((v.indexOf(",") > -1 ) ? v.split(",")[0] : v));
	
	// get the value after the decimal point
	var vd = (v.indexOf(",") > -1) ? v.split(",")[1] : "";
	var _vd = vd;
	
	var isNegative = (vn != 0 && vn == ('-'+this.abs(vn)));

	// check for masking operations
	var show = {
		"$" : /^[\$]/.test(m),
		"(": (isNegative && (m.indexOf("(") > -1)),
		"+" : ( (m.indexOf("+") != -1) && !isNegative )
	}
	show["-"] = (isNegative && (!show["("] || (m.indexOf("-") != -1)));


	// replace all non-place holders from the mask
	m = m.replace(/[^#0.,]*/gi, "");
	/*
		make sure there are the correct number of decimal places
	*/
	// get number of digits after decimal point in mask
	var dm = (m.indexOf(",") > -1 ) ? m.split(",")[1] : "";
	if( dm.length == 0 ){
		vi = vi;
		vd = "";
	} else {
		// find the last zero, which indicates the minimum number
		// of decimal places to show
		var md = dm.lastIndexOf("0")+1;
		// if the number of decimal places is greater than the mask, then round off
		if( vd.length > dm.length ) vd = vd.substring(0, dm.length);
		// otherwise, pad the string w/the required zeros
		else while( vd.length < md ) vd += "0";
	}

	/*
		pad the int with any necessary zeros
	*/
	// get number of digits before decimal point in mask
	var im = (m.indexOf(",") > -1 ) ? m.split(",")[0] : m;
	im = im.replace(/[^0#]+/gi, "");
	// find the first zero, which indicates the minimum length
	// that the value must be padded w/zeros
	var mv = im.indexOf("0")+1;
	// if there is a zero found, make sure it's padded
	if( mv > 0 ){
		mv = im.length - mv + 1;
		while( vi.length < mv ) vi = "0" + vi;
	}


	/*
		check to see if we need commas in the thousands place holder
	*/
	if( /[#0]+.[#0]{3}/.test(m) ){
		// add the commas as the place holder
		var x = [], i=0, n=vi;
		while( n.length > 3){
			x[i] = "00" + n.substr(n.length - 3);
			x[i] = x[i].substring(x[i].length - 3);
			n = n.substr(0, n.length - 3);
			i++;
		}
		x[i] = n;
		vi = x.reverse().join(".");
	}


	/*
		combine the new value together
	*/
	if( (vd.length > 0 && !this.allowPartial) || ((dm.length > 0) && this.allowPartial && (v.indexOf(",") > -1) && (_vd.length >= vd.length)) ){
		v = vi + "," + vd;
	} else if( (dm.length > 0) && this.allowPartial && (v.indexOf(",") > -1) && (_vd.length < vd.length) ){
		v = vi + "," + _vd;
	} else {
		v = vi;
	}
	if( show["$"] ) v = this.mask.replace(/(^[\$])(.+)/gi, "$") + v;
	if( show["+"] ) v = "+" + v;
	if( show["-"] ) v = "-" + v;
	if( show["("] ) v = "(" + v + ")";
	return v;
}

function abs(value)
{
	return (value.charAt() == '-')?value.substr(1):value;
}


function formatDate(_v){
	var v = _v, m = this.mask;
	var a, e, mm, dd, yy, x, s;
	var isFull = true;
	var partes = 0;
	
	
	_v = String(_v).replace(/[^\d\/]*/gi, "");
	
	a = m.split(/[^mdy]+/);

	s = m.split(/[mdy]+/);
	if( s[0].length == 0 ) s.splice(0, 1);

	var nv = "";
	var partNumber = ""
	
	for(var i = 0, j = 0; i < _v.length && j < m.length ;i++, j++ ){
		if(_v.charAt(i) == s[partes]){
			
			var partNumberTmp=partNumber;
			
			while(partNumberTmp.length < a[partes].length){
				partNumberTmp = "0"+partNumberTmp;
				j++;
			}
			
			nv += partNumber + s[partes];
			partNumber = "";
			partes++;
		}
		else if(!isNaN(Number(_v.charAt(i)))){
			x = m.charAt(j).toLowerCase();
			if(x != "m" && x != "d" && x != "y"){
				nv += partNumber + s[partes];
				partNumber = "";
				partes++;
			}
			else{
				partNumber += _v.charAt(i);
			}	
			
		}
	}

	nv += partNumber;
	return nv;
}


Mask.prototype.setNumber = formatNumber;

Mask.prototype.setDate = function (_v){
	var v = _v, m = this.mask;
	var a, e, mm, dd, yy, x, s;

	// split mask into array, to see position of each day, month & year
	a = m.split(/[^mdy]+/);
	// split mask into array, to get delimiters
	s = m.split(/[mdy]+/);
	// convert the string into an array in which digits are together
	e = v.split(/[^0-9]/);
	
	if( s[0].length == 0 ) s.splice(0, 1);

	for( var i=0; i < a.length; i++ ){
		x = a[i].charAt(0).toLowerCase();
		if( x == "m" ) mm = parseInt(e[i], 10)-1;
		else if( x == "d" ) dd = parseInt(e[i], 10);
		else if( x == "y" ) yy = parseInt(e[i], 10);
	}

	// if year is abbreviated, guess at the year
	if( String(yy).length < 3 ){
		yy = 2000 + yy;
		if( (new Date()).getFullYear()+5 < yy ) yy = yy - 100;
	}

	// create date object
	var d = new Date(yy, mm, dd);

	if( d.getDate() != dd ) return this.throwError(1, "An invalid day was entered.", _v);
	else if( d.getMonth() != mm ) return this.throwError(2, "An invalid month was entered.", _v);

	var nv = "";

	for( i=0; i < a.length; i++ ){
		x = a[i].charAt(0).toLowerCase();
		if( x == "m" ){
			mm++;
			if( a[i].length == 2 ){
				mm = "0" + mm;
				mm = mm.substring(mm.length-2);
			}
			nv += mm;
		} else if( x == "d" ){
			if( a[i].length == 2 ){
				dd = "0" + dd;
				dd = dd.substring(dd.length-2);
			}
			nv += dd;
		} else if( x == "y" ){
			if( a[i].length == 2 ) nv += d.getYear();
			else nv += d.getFullYear();
		}

		if( i < a.length-1 ) nv += s[i];
	}

	return nv;
}

Mask.prototype.setDateKeyPress = function (_v, _d){
	var v = _v, m = this.mask, k = v.charAt(v.length-1);
	var a, e, c, ml, vl, mm = "", dd = "", yy = "", x, p, z;

	if( _d == true ){
		while( (/[^0-9]/gi).test(v.charAt(v.length-1)) ) v = v.substring(0, v.length-1);
		if( (/[^0-9]/gi).test(this.strippedValue.charAt(this.strippedValue.length-1)) ) v = v.substring(0, v.length-1);
		if( v.length == 0 ) return "";
	}

	// split mask into array, to see position of each day, month & year
	a = m.split(/[^mdy]/);
	// split mask into array, to get delimiters
	s = m.split(/[mdy]+/);
	// mozilla wants to add an empty array element which needs removed
	if( s[0].length == 0 ) s.splice(0,1);
	// convert the string into an array in which digits are together
	e = v.split(/[^0-9]/);
	// position in mask
	p = (e.length > 0) ? e.length-1 : 0;
	// determine what mask value the user is currently entering
	c = a[p].charAt(0);
	// determine the length of the current mask value
	ml = a[p].length;

	for( var i=0; i < e.length; i++ ){
		x = a[i].charAt(0).toLowerCase();
		if( x == "m" ) mm = parseInt(e[i], 10)-1;
		else if( x == "d" ) dd = parseInt(e[i], 10);
		else if( x == "y" ) yy = parseInt(e[i], 10);
	}
	
	
	var nv = "";
	var j=0;

	for( i=0; i < e.length; i++ ){
		x = a[i].charAt(0).toLowerCase();
	
		if( x == "m" ){
			z = ((/[^0-9]/).test(k) && c == "m");
			mm++;
			if( (e[i].length == 2 && mm < 10) || (a[i].length == 2 && c != "m") || (mm > 1 && c == "m") || (z && a[i].length == 2) ){
				mm = "0" + mm;
				mm = mm.substring(mm.length-2);
			}
			vl = String(mm).length;
			ml = 2;
			nv += mm;
		} else if( x == "d" ){
			z = ((/[^0-9]/).test(k) && c == "d");
			if( (e[i].length == 2 && dd < 10) || (a[i].length == 2 && c != "d") || (dd > 3 && c == "d") || (z && a[i].length == 2) ){
				dd = "0" + dd;
				dd = dd.substring(dd.length-2);
			}
			vl = String(dd).length;
			ml = 2;
			nv += dd;
		} else if( x == "y" ){
			z = ((/[^0-9]/).test(k) && c == "y");
			if( c == "y" ) yy = String(yy);
			else {
				if( a[i].length == 2 ) yy = d.getYear();
				else yy = d.getFullYear();
			}
			if( (e[i].length == 2 && yy < 10) || (a[i].length == 2 && c != "y") || (z && a[i].length == 2) ){
				yy = "0" + yy;
				yy = yy.substring(yy.length-2);
			}
			ml = a[i].length;
			vl = String(yy).length;
			nv += yy;
		}

		if( ((ml == vl || z) && (x == c) && (i < s.length)) || (i < s.length && x != c ) ) nv += s[i];
	}

	if( nv.length > m.length ) nv = nv.substring(0, m.length);

	this.strippedValue = (nv == "NaN") ? "" : nv;

	return this.strippedValue;
}

function qEvent(e){
	// routine for NS, Opera, etc DOM browsers
	if( window.Event ){
		var isKeyPress = (e.type.substring(0,3) == "key");

		this.keyCode = (isKeyPress) ? parseInt(e.which, 10) : 0;
		this.button = (!isKeyPress) ? parseInt(e.which, 10) : 0;
		this.srcElement = e.target;
		this.type = e.type;
		this.x = e.pageX;
		this.y = e.pageY;
		this.screenX = e.screenX;
		this.screenY = e.screenY;
		if( document.layers ){
			this.altKey = ((e.modifiers & Event.ALT_MASK) > 0);
			this.ctrlKey = ((e.modifiers & Event.CONTROL_MASK) > 0);
			this.shiftKey = ((e.modifiers & Event.SHIFT_MASK) > 0);
			this.keyCode = this.translateKeyCode(this.keyCode);
		} else {
			this.altKey = e.altKey;
			this.ctrlKey = e.ctrlKey;
			this.shiftKey = e.shiftKey;
		}
	// routine for Internet Explorer DOM browsers
	} else {
		e = window.event;
		this.keyCode = parseInt(e.keyCode, 10);
		this.button = e.button;
		this.srcElement = e.srcElement;
		this.type = e.type;
		if( document.all ){
			this.x = e.clientX + document.body.scrollLeft;
			this.y = e.clientY + document.body.scrollTop;
		} else {
			this.x = e.clientX;
			this.y = e.clientY;
		}
		this.screenX = e.screenX;
		this.screenY = e.screenY;
		this.altKey = e.altKey;
		this.ctrlKey = e.ctrlKey;
		this.shiftKey = e.shiftKey;
	}
	if( this.button == 0 ){
		this.setKeyPressed(this.keyCode);
		this.keyChar = String.fromCharCode(this.keyCode);
	}
}

// this method will try to remap the keycodes so the keycode value
// returned will be consistent. this doesn't work for all cases,
// since some browsers don't always return a unique value for a
// key press.
qEvent.prototype.translateKeyCode = function (i){
	var l = {};
	// remap NS4 keycodes to IE/W3C keycodes
	if( !!document.layers ){
		if( this.keyCode > 96 && this.keyCode < 123 ) return this.keyCode - 32;
		l = {
			96:192,126:192,33:49,64:50,35:51,36:52,37:53,94:54,38:55,42:56,40:57,41:48,92:220,124:220,125:221,
			93:221,91:219,123:219,39:222,34:222,47:191,63:191,46:190,62:190,44:188,60:188,45:189,95:189,43:187,
			61:187,59:186,58:186,
			"null": null
		}
	}
	return (!!l[i]) ? l[i] : i;
}

// try to determine the actual value of the key pressed
qEvent.prototype.setKP = function (i, s){
	this.keyPressedCode = i;
	this.keyNonChar = (typeof s == "string");
	this.keyPressed = (this.keyNonChar) ? s : String.fromCharCode(i);
	this.isNumeric = (parseInt(this.keyPressed, 10) == this.keyPressed);
	this.isAlpha = ((this.keyCode > 64 && this.keyCode < 91) && !this.altKey && !this.ctrlKey);
	return true;
}

// try to determine the actual value of the key pressed
qEvent.prototype.setKeyPressed = function (i){
	var b = this.shiftKey;
	if( !b && (i > 64 && i < 91) ) return this.setKP(i + 32);
	if( i > 95 && i < 106 ) return this.setKP(i - 48);
	
	switch( i ){
		case 49: case 51: case 52: case 53: if( b ) i = i - 16; break;
		case 50: if( b ) i = 64; break;
		case 54: if( b ) i = 94; break;
		case 55: if( b ) i = 38; break;
		case 56: if( b ) i = 42; break;
		case 57: if( b ) i = 40; break;
		case 48: if( b ) i = 41; break;
		case 192: if( b ) i = 126; else i = 96; break;
		case 189: if( b ) i = 95; else i = 45; break;
		case 187: if( b ) i = 43; else i = 61; break;
		case 220: if( b ) i = 124; else i = 92; break;
		case 221: if( b ) i = 125; else i = 93; break;
		case 219: if( b ) i = 123; else i = 91; break;
		case 222: if( b ) i = 34; else i = 39; break;
		case 186: if( b ) i = 58; else i = 59; break;
		case 191: if( b ) i = 63; else i = 47; break;
		case 190: if( b ) i = 62; else i = 46; break;
		case 188: if( b ) i = 60; else i = 44; break;

		case 106: case 57379: i = 42; break;
		case 107: case 57380: i = 43; break;
		case 109: case 57381: i = 45; break;
		case 110: i = 46; break;
		case 111: case 57378: i = 47; break;

		case 8: return this.setKP(i, "[backspace]");
		case 9: return this.setKP(i, "[tab]");
		case 13: return this.setKP(i, "[enter]");
		case 16: case 57389: return this.setKP(i, "[shift]");
		case 17: case 57390: return this.setKP(i, "[ctrl]");
		case 18: case 57388: return this.setKP(i, "[alt]");
		case 19: case 57402: return this.setKP(i, "[break]");
		case 20: return this.setKP(i, "[capslock]");
		case 32: return this.setKP(i, "[space]");
		case 91: return this.setKP(i, "[windows]");
		case 93: return this.setKP(i, "[properties]");

		case 33: case 57371: return this.setKP(i*-1, "[pgup]");
		case 34: case 57372: return this.setKP(i*-1, "[pgdown]");
		case 35: case 57370: return this.setKP(i*-1, "[end]");
		case 36: case 57369: return this.setKP(i*-1, "[home]");
		case 37: case 57375: return this.setKP(i*-1, "[left]");
		case 38: case 57373: return this.setKP(i*-1, "[up]");
		case 39: case 57376: return this.setKP(i*-1, "[right]");
		case 40: case 57374: return this.setKP(i*-1, "[down]");
		case 45: case 57382: return this.setKP(i*-1, "[insert]");
		case 46: case 57383: return this.setKP(i*-1, "[delete]");
		case 144: case 57400: return this.setKP(i*-1, "[numlock]");
	}
	
	if( i > 111 && i < 124 ) return this.setKP(i*-1, "[f" + (i-111) + "]");

	return this.setKP(i);
}

// define the addEvent(oElement, sEvent, sCmd, bAppend) function
function $addEvent(o, _e, c, _b){
	var e = _e.toLowerCase(), b = (typeof _b == "boolean") ? _b : true, x = (o[e]) ? o[e].toString() : "";
	// strip out the body of the function
	x = x.substring(x.indexOf("{")+1, x.lastIndexOf("}"));
	x = ((b) ? (x + c) : (c + x)) + "\n";
	return o[e] = (!!window.Event) ? new Function("event", x) : new Function(x);
}
