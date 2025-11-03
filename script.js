let btn=document.getElementById("btn");
let sd=document.getElementById("sd");
btn.addEventListener("click",function(){
    sd.classList.add("flutter");
    setTimeout(function(){
        sd.classList.remove("flutter");
    }, 10000);
});