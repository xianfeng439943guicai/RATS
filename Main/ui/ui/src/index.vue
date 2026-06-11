<script>


</script>

<template>
<el-container class="home-container">
  <el-header class="header-container">RATS</el-header>
  <el-container class="index-container">
    <el-aside class="aside-container">
      <el-menu
          default-active="2"
          class="el-menu-vertical-demo"


      >
        <el-sub-menu index="1">
          <template #title>
            <el-icon><location/></el-icon>
            <span>RATS</span>
          </template>
          <el-menu-item-group title="菜单一">
            <router-link to="/index" style="background-color:transparent"><el-menu-item index="index">消息</el-menu-item></router-link>
            <router-link to="/number" style="background-color:transparent"><el-menu-item index="number">统计人数</el-menu-item></router-link>

          </el-menu-item-group>
        </el-sub-menu>
      </el-menu>
    </el-aside>
    <el-main class="main-container">

      <router-view></router-view>
    </el-main>
  </el-container>




</el-container>




  <!--
    <div class="canvas">
      <table>
        <tbody>
        <tr>
          {{ responseData }}
        </tr>
        </tbody>

      </table>
      <br>
      <div class="button">
        <input type="text" v-model="inputValue" placeHolder="请输入">
        <br><br>
        <button @click="insert" id="insert" class="insert">提交</button>
        <button @click="delete" id="delete" class="delete">删除</button>
      </div>
    </div>
    -->


</template>




<style scoped>

.home-container{
  width:100vh;
  height:100vh;

}
.header-container{
  width:100vh;
  height:30vh;
}
.index-container{
  width:100vh;
  height:70vh;}
.aside-container{
  width:30vh;
  height:70vh;}

.main-container{
  width:70vh;
  height:70vh;}

input {
  padding: 10px;
  margin-top: 10px;
  width: 200px;
}

button.insert {
  background-color: #00bfff;
  background-size: 10px;
  margin: 5px;
}

button.delete {
  background-color: white;
  background-size: 10px;
}

div.canvas {
  background-color: #039aff;
  border: 2px solid blue;
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;

}

table {
  background-color: white;
  width: 640px;
  height: 480px;
  border: 1px solid black;
  top: 60px;
  left: 640px;
  position: absolute;
}

div.button {
  position: absolute;
  top: 720px;
  left: 800px;
}


</style>
