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
(function(){"use strict";const e=function(){}.bind();const noopthisfn=function(){return this};const noopnullfn=function(){return null};const nooparrayfn=function(){return[]};const noopstrfn=function(){return""};const t={addEventListener:noopthisfn,enableSyncLoading:e,setRefreshUnfilledSlots:e};const n={addEventListener:noopthisfn,setContent:e};const PassbackSlot=function(){};let i=PassbackSlot.prototype;i.display=e;i.get=noopnullfn;i.set=noopthisfn;i.setClickUrl=noopthisfn;i.setTagForChildDirectedTreatment=noopthisfn;i.setTargeting=noopthisfn;i.updateTargetingFromMap=noopthisfn;const o={addEventListener:noopthisfn,clear:e,clearCategoryExclusions:noopthisfn,clearTagForChildDirectedTreatment:noopthisfn,clearTargeting:noopthisfn,collapseEmptyDivs:e,defineOutOfPagePassback:function(){return new PassbackSlot},definePassback:function(){return new PassbackSlot},disableInitialLoad:e,display:e,enableAsyncRendering:e,enableLazyLoad:e,enableSingleRequest:e,enableSyncRendering:e,enableVideoAds:e,get:noopnullfn,getAttributeKeys:nooparrayfn,getTargeting:nooparrayfn,getTargetingKeys:nooparrayfn,getSlots:nooparrayfn,refresh:e,removeEventListener:e,set:noopthisfn,setCategoryExclusion:noopthisfn,setCentering:e,setCookieOptions:noopthisfn,setForceSafeFrame:noopthisfn,setLocation:noopthisfn,setPublisherProvidedId:noopthisfn,setPrivacySettings:noopthisfn,setRequestNonPersonalizedAds:noopthisfn,setSafeFrameConfig:noopthisfn,setTagForChildDirectedTreatment:noopthisfn,setTargeting:noopthisfn,setVideoContent:noopthisfn,updateCorrelator:e};const SizeMappingBuilder=function(){};i=SizeMappingBuilder.prototype;i.addSize=noopthisfn;i.build=noopnullfn;const Slot=function(){};i=Slot.prototype;i.addService=noopthisfn;i.clearCategoryExclusions=noopthisfn;i.clearTargeting=noopthisfn;i.defineSizeMapping=noopthisfn;i.get=noopnullfn;i.getAdUnitPath=nooparrayfn;i.getAttributeKeys=nooparrayfn;i.getCategoryExclusions=nooparrayfn;i.getDomId=noopstrfn;i.getResponseInformation=noopnullfn;i.getSlotElementId=noopstrfn;i.getSlotId=noopthisfn;i.getTargeting=nooparrayfn;i.getTargetingKeys=nooparrayfn;i.set=noopthisfn;i.setCategoryExclusion=noopthisfn;i.setClickUrl=noopthisfn;i.setCollapseEmptyDiv=noopthisfn;i.setTargeting=noopthisfn;i.updateTargetingFromMap=noopthisfn;const r=window.googletag||{};const s=r.cmd||[];r.apiReady=true;r.cmd=[];r.cmd.push=function(e){try{e()}catch(e){}return 1};r.companionAds=function(){return t};r.content=function(){return n};r.defineOutOfPageSlot=function(){return new Slot};r.defineSlot=function(){return new Slot};r.destroySlots=e;r.disablePublisherConsole=e;r.display=e;r.enableServices=e;r.getVersion=noopstrfn;r.pubads=function(){return o};r.pubadsReady=true;r.setAdIframeTitle=e;r.sizeMapping=function(){return new SizeMappingBuilder};window.googletag=r;while(s.length!==0){r.cmd.push(s.shift())}})();