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
(function(){"use strict";const noopfn=function(){};const Gaq=function(){};Gaq.prototype.Na=noopfn;Gaq.prototype.O=noopfn;Gaq.prototype.Sa=noopfn;Gaq.prototype.Ta=noopfn;Gaq.prototype.Va=noopfn;Gaq.prototype._createAsyncTracker=noopfn;Gaq.prototype._getAsyncTracker=noopfn;Gaq.prototype._getPlugin=noopfn;Gaq.prototype.push=function(t){if(typeof t==="function"){t();return}if(Array.isArray(t)===false){return}if(typeof t[0]==="string"&&/(^|\.)_link$/.test(t[0])&&typeof t[1]==="string"){try{window.location.assign(t[1])}catch(t){}}if(t[0]==="_set"&&t[1]==="hitCallback"&&typeof t[2]==="function"){t[2]()}};const t=function(){const t={};const e=["_addIgnoredOrganic _addIgnoredRef _addItem _addOrganic","_addTrans _clearIgnoredOrganic _clearIgnoredRef _clearOrganic","_cookiePathCopy _deleteCustomVar _getName _setAccount","_getAccount _getClientInfo _getDetectFlash _getDetectTitle","_getLinkerUrl _getLocalGifPath _getServiceMode _getVersion","_getVisitorCustomVar _initData _linkByPost","_setAllowAnchor _setAllowHash _setAllowLinker _setCampContentKey","_setCampMediumKey _setCampNameKey _setCampNOKey _setCampSourceKey","_setCampTermKey _setCampaignCookieTimeout _setCampaignTrack _setClientInfo","_setCookiePath _setCookiePersistence _setCookieTimeout _setCustomVar","_setDetectFlash _setDetectTitle _setDomainName _setLocalGifPath","_setLocalRemoteServerMode _setLocalServerMode _setReferrerOverride _setRemoteServerMode","_setSampleRate _setSessionTimeout _setSiteSpeedSampleRate _setSessionCookieTimeout","_setVar _setVisitorCookieTimeout _trackEvent _trackPageLoadTime","_trackPageview _trackSocial _trackTiming _trackTrans","_visitCode"].join(" ").split(/\s+/);for(const o of e){t[o]=noopfn}t._getLinkerUrl=function(t){return t};t._link=function(t){if(typeof t!=="string"){return}try{window.location.assign(t)}catch(t){}};return t}();const Gat=function(){};Gat.prototype._anonymizeIP=noopfn;Gat.prototype._createTracker=noopfn;Gat.prototype._forceSSL=noopfn;Gat.prototype._getPlugin=noopfn;Gat.prototype._getTracker=function(){return t};Gat.prototype._getTrackerByName=function(){return t};Gat.prototype._getTrackers=noopfn;Gat.prototype.aa=noopfn;Gat.prototype.ab=noopfn;Gat.prototype.hb=noopfn;Gat.prototype.la=noopfn;Gat.prototype.oa=noopfn;Gat.prototype.pa=noopfn;Gat.prototype.u=noopfn;const e=new Gat;window._gat=e;const o=new Gaq;(function(){const t=window._gaq||[];if(Array.isArray(t)){while(t[0]){o.push(t.shift())}}})();window._gaq=o.qf=o})();