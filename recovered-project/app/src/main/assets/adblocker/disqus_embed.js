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
(function(){"use strict";const t=document.getElementById(window.disqus_container_id||"disqus_thread");if(t===null){return}const e=document.createElement("button");e.textContent="Disqus blocked by uBlock Origin: click to unblock";e.type="button";t.appendChild(e);const loadDisqus=function(n){e.removeEventListener("click",loadDisqus);t.removeChild(e);const o=document.createElement("script");o.async=true;const c=Date.now().toString();o.src="//"+window.disqus_shortname+".disqus.com/embed.js?_=1457540"+c.slice(-6);document.body.appendChild(o);n.preventDefault();n.stopPropagation()};e.addEventListener("click",loadDisqus)})();