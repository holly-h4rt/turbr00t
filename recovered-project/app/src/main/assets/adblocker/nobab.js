/*******************************************************************************

    uBlock Origin - a browser extension to block requests.
    Copyright (C) 2019-present Raymond Hill

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see {http://www.gnu.org/licenses/}.

    Home: https://github.com/gorhill/uBlock
*/
(function(){"use strict";const e=[["blockadblock"],["babasbm"],[/getItem\('babn'\)/],["getElementById","String.fromCharCode","ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789","charAt","DOMContentLoaded","AdBlock","addEventListener","doScroll","fromCharCode","<<2|r>>4","sessionStorage","clientWidth","localStorage","Math","random"]];const check=function(t){for(let n=0;n<e.length;n++){const o=e[n];let r=0;for(let e=0;e<o.length;e++){const n=o[e];const i=n instanceof RegExp?t.search(n):t.indexOf(n);if(i!==-1){r+=1}}if(r/o.length>=.8){return true}}return false};window.eval=new Proxy(window.eval,{apply:function(e,t,n){const o=n[0];if(typeof o!=="string"||!check(o)){return e.apply(t,n)}if(document.body){document.body.style.removeProperty("visibility")}let r=document.getElementById("babasbmsgx");if(r){r.parentNode.removeChild(r)}}});window.setTimeout=new Proxy(window.setTimeout,{apply:function(e,t,n){const o=n[0];if(typeof o!=="string"||/\.bab_elementid.$/.test(o)===false){return e.apply(t,n)}}})})();