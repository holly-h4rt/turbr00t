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
(function(){"use strict";let e="{{1}}";if(e==="{{1}}"){e=""}let t="{{2}}";if(t==="{{2}}"){t=""}let n="{{3}}";if(n==="{{3}}"){n=""}const o=/\blog\b/.test(n)?console.log.bind(console):()=>{};const s=/^[01]?$/.test(e)===false;let i="";let r=true;let l=-1;if(s){i=e;if(i.startsWith("!")){r=false;i=i.slice(1)}l=parseInt(t);if(isNaN(l)){l=-1}}else{i=t;if(e==="0"){r=false}}if(i===""){i=".?"}else if(/^\/.+\/$/.test(i)){i=i.slice(1,-1)}else{i=i.replace(/[.*+?^${}()|[\]\\]/g,"\\$&")}const f=new RegExp(i);const createDecoy=function(e,t,n){const o=document.createElement(e);o[t]=n;o.style.setProperty("height","1px","important");o.style.setProperty("position","fixed","important");o.style.setProperty("top","-1px","important");o.style.setProperty("width","1px","important");document.body.appendChild(o);setTimeout((()=>o.remove()),l*1e3);return o};window.open=new Proxy(window.open,{apply:function(e,t,s){o("window.open:",...s);const i=s[0];if(f.test(i)!==r){return e.apply(t,s)}if(l<0){return null}const c=/\bobj\b/.test(n)?createDecoy("object","data",i):createDecoy("iframe","src",i);let p=c.contentWindow;if(typeof p==="object"&&p!==null){Object.defineProperty(p,"closed",{value:false})}else{const e=function(){}.bind(self);p=new Proxy(self,{get:function(t,n){if(n==="closed"){return false}const o=Reflect.get(...arguments);if(typeof o==="function"){return e}return t[n]},set:function(){return Reflect.set(...arguments)}})}if(/\blog\b/.test(n)){p=new Proxy(p,{get:function(e,t){o("window.open / get",t,"===",e[t]);return Reflect.get(...arguments)},set:function(e,t,n){o("window.open / set",t,"=",n);return Reflect.set(...arguments)}})}return p}})})();