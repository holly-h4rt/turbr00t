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
(function(){"use strict";window.adsbygoogle=window.adsbygoogle||{length:0,loaded:true,push:function Si(){this.length+=1}};const t=document.querySelectorAll(".adsbygoogle");const e="height:1px!important;max-height:1px!important;max-width:1px!important;width:1px!important;";for(let o=0;o<t.length;o++){const t=document.createElement("iframe");const n=`aswift_${o+1}`;if(document.querySelector(`iframe#${n}`)!==null){continue}t.id=n;t.style=e;const i=document.createElement("iframe");i.id=`google_ads_frame${o}`;t.appendChild(i);document.body.appendChild(t)}})();