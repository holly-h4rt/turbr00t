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
(function(){"use strict";const noopfn=function(){};const Fab=function(){};Fab.prototype.check=noopfn;Fab.prototype.clearEvent=noopfn;Fab.prototype.emitEvent=noopfn;Fab.prototype.on=function(o,e){if(!o){e()}return this};Fab.prototype.onDetected=function(){return this};Fab.prototype.onNotDetected=function(o){o();return this};Fab.prototype.setOption=noopfn;const o=new Fab,e={get:function(){return Fab},set:function(){}},n={get:function(){return o},set:function(){}};if(window.hasOwnProperty("FuckAdBlock")){window.FuckAdBlock=Fab}else{Object.defineProperty(window,"FuckAdBlock",e)}if(window.hasOwnProperty("BlockAdBlock")){window.BlockAdBlock=Fab}else{Object.defineProperty(window,"BlockAdBlock",e)}if(window.hasOwnProperty("SniffAdBlock")){window.SniffAdBlock=Fab}else{Object.defineProperty(window,"SniffAdBlock",e)}if(window.hasOwnProperty("fuckAdBlock")){window.fuckAdBlock=o}else{Object.defineProperty(window,"fuckAdBlock",n)}if(window.hasOwnProperty("blockAdBlock")){window.blockAdBlock=o}else{Object.defineProperty(window,"blockAdBlock",n)}if(window.hasOwnProperty("sniffAdBlock")){window.sniffAdBlock=o}else{Object.defineProperty(window,"sniffAdBlock",n)}})();