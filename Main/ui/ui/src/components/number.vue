

<template>
  Welcome<br/>
  <input id="text" type="text" /><button onclick="send()">Send</button>    <button onclick="closeWebSocket()">Close</button>
  <div id="message">
  </div>
</template>

<script type="text/javascript">


//判断当前浏览器是否支持WebSocket

//if('WebSocket' in window){
  const onlinenum = new WebSocket("/ws");
//}
//else{
//  alert('Not support websocket')
//}

//连接发生错误的回调方法
onlinenum.onerror = function(){
  setMessageInnerHTML("error");
};

//连接成功建立的回调方法
onlinenum.onopen = function(event){
  setMessageInnerHTML("open");
}

//接收到消息的回调方法
onlinenum.onmessage = function(event){
  setMessageInnerHTML(event.data);
}

//连接关闭的回调方法
onlinenum.onclose = function(){
  setMessageInnerHTML("close");
}

//监听窗口关闭事件，当窗口关闭时，主动去关闭websocket连接，防止连接还没断开就关闭窗口，server端会抛异常。
window.onbeforeunload = function(){
  onlinenum.close();
}

//将消息显示在网页上
function setMessageInnerHTML(innerHTML){
  document.getElementById('message').innerHTML += innerHTML + '<br/>';
}

//关闭连接
function closeWebSocket(){
  onlinenum.close();
}

//发送消息
function send(){
  const message = document.getElementById('text').value;
  onlinenum.send(message);
}
</script>