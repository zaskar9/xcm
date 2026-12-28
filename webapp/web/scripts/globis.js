/*
 *  array to store the names of the button images 
 */
var buttons;

/*
 *  stores the name of the current tab, i.e. the tab, that cannot be fliped
 */
var current;

/*
 *  counter used to index all images 
 */
var counter = -1;

/*
 *  test wheter browser supports hover navigations 
 */
var hover = (((navigator.appName == "Netscape") && (parseInt(navigator.appVersion) >= 3 )) || 
            ((navigator.appName == "Microsoft Internet Explorer") && (parseInt(navigator.appVersion) >= 4 )));
        
/*
 *  parses the given query string and returns an object with all values
 *  return:  object containing the values in ther query string
 */
function getArgs() {
   var query = window.location.search.substring(1);
   var args = new Object();
   var pairs = query.split("&");
   for(var i = 0; i < pairs.length; i++) {
      var pos = pairs[i].indexOf('=');
      if (pos == -1) continue;
      var argname = pairs[i].substring(0,pos);
      var value = pairs[i].substring(pos+1);
      args[argname] = unescape(value);
   }
   return args;
}

/* 
 *  initialize the navigation component 
 *  length:  specifies how many buttons there are in the navigation
 */
function initNavigation(length) {
   buttons = new Array(length);
   if (getArgs().db_mview) current = keywords[1];
   var rExp = new RegExp(getArgs().db_mview, "gi");
	var len = keywords.length;
	for (i = 0; i < len; i = i+2) {
		var rExp = new RegExp(keywords[i], "gi");
		if (getArgs().db_mview && getArgs().db_mview.search(rExp) >= 0) {
			current = keywords[i+1];
			break;
		}
	}
}

/*
 *  register the two versions of a button image under a given name
 *  name:    name of the button as it occurs in the html code
 *  pSrc:    source of the positive image
 *  nSrc:    source of the negative image
 *  return:  id assigned to this image (for use in 'flip')
 */
function register(pName, pPicSrc, nPicSrc, eName, pEdgeSrc, nEdgeSrc, active) {
   var button = new Object();
   counter++;
   if (typeof current == 'undefined') {
      current = pName;
   }
   button['pictName'] = pName;
   button['edgeName'] = eName;
   var pos = new Object();
   pos['bPicture'] = new Image(); pos['bPicture'].src = pPicSrc;
   pos['ePicture'] = new Image(); pos['ePicture'].src = pEdgeSrc;
   button['positive'] = pos;
   var neg = new Object();
   neg['bPicture'] = new Image(); neg['bPicture'].src = nPicSrc;
   neg['ePicture'] = new Image(); neg['ePicture'].src = nEdgeSrc;
   button['negative'] = neg;
   button['locked'] = (current == pName);
   button['active'] = active;
   buttons[counter] = button;
   return counter;
}

/*
 *  flips an image identified by its id, to be either negative or positive
 *  id:        the id of the image (assigned by 'register')
 *  positive:  true if the image should flip to positive, false otherwise
 */
function flip(id, positive) {
   var button = buttons[id];
   var pName = button.pictName;
   var eName = button.edgeName;
   if ((!button.locked || positive) && button.active) {
      if (positive) {
         document.images[pName].src = button.positive.bPicture.src;
         document.images[eName].src = button.positive.ePicture.src;
      } else {
         document.images[pName].src = button.negative.bPicture.src;
         document.images[eName].src = button.negative.ePicture.src;
      }
   }
}

/*
 *  activates the navigation component, i.e. sets the locked tab to active
 *  and the 'active' flag to true.
 */
function activateNavigation() {
   var i;
   var id;
   for (i = 0; i < buttons.length; i++) {
      if (buttons[i].locked) {
         id = i;
      }
   }
   flip(id, true);
}

/*
 *
 */
function initPage() {
   activateNavigation();
}