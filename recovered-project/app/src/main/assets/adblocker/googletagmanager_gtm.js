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
(function(){"use strict";const noopfn=function(){};const Tracker=function(){};const n=Tracker.prototype;n.get=noopfn;n.set=noopfn;n.send=noopfn;const t=window;const e=t.GoogleAnalyticsObject||"ga";const c=t[e];const ga=function(){const n=arguments.length;if(n===0){return}const t=Array.from(arguments);let fn;let e=t[n-1];if(e instanceof Object&&e.hitCallback instanceof Function){fn=e.hitCallback}else if(e instanceof Function){fn=()=>{e(ga.create())}}else{const n=t.indexOf("hitCallback");if(n!==-1&&t[n+1]instanceof Function){fn=t[n+1]}}if(fn instanceof Function===false){return}try{fn()}catch(n){}};ga.create=function(){return new Tracker};ga.getByName=function(){return new Tracker};ga.getAll=function(){return[new Tracker]};ga.remove=noopfn;ga.loaded=true;t[e]=ga;const o=t.dataLayer;if(o instanceof Object){if(o.hide instanceof Object&&typeof o.hide.end==="function"){o.hide.end();o.hide.end=()=>{}}if(typeof o.push==="function"){const doCallback=function(n){if(n instanceof Object===false){return}if(typeof n.eventCallback!=="function"){return}setTimeout(n.eventCallback,1);n.eventCallback=()=>{}};o.push=new Proxy(o.push,{apply:function(n,t,e){doCallback(e[0]);return Reflect.apply(n,t,e)}});if(Array.isArray(o)){const n=o.slice();for(const t of n){doCallback(t)}}}}if(c instanceof Function&&Array.isArray(c.q)){const n=c.q.slice();c.q.length=0;for(const t of n){ga(...t)}}})();