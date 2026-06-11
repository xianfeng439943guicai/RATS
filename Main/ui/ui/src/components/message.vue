<template>

  <!--<el-table :data="this.responseData" border style="width: 100%">
    <el-table-column prop="id" label="id" width="180" />
    <el-table-column prop="text" label=text width="180" />

  </el-table>-->
  <el-splitter layout="vertical">
    <br>
    <el-splitter-panel>

      <el-scrollbar>
        <el-card>
          <p v-for="item in responseData" :key="item"
             style="margin-bottom: 18px;  border-radius:5px; ">
            <el-button @click="copy(item)" v-if="item.patterm===1">复制</el-button>
            <el-button @click="download(item)" v-if="item.patterm===2">下载</el-button>
            <el-button @click="delete1(item)">删除</el-button>
            <pre style="background-color: #039aff;" v-if="item.patterm===1">{{ item.text }}</pre>
            <pre style="background-color: #00bfff;" v-if="item.patterm===2">{{ item.text }}</pre>

          </p>
        </el-card>

      </el-scrollbar>

    </el-splitter-panel>
    <br>
    <el-splitter-panel>

      <el-input type="textarea" :autosize="{minRows:10,maxRows:100}" v-model="inputValue"
                placeholder="请输入内容"></el-input>

    </el-splitter-panel>
    <br>

    <el-splitter-panel>

      <el-button type="primary" @click="insert">提交</el-button>
      <el-upload :action="uploadUrl" :multiple="false" :limit="1" :on-success="upload" >
        <el-button type="primary" @click="upload">上传</el-button>
      </el-upload>

    </el-splitter-panel>
    <br>
  </el-splitter>


</template>
<style scoped>


</style>

<script>

import axios from 'axios';





export default {

  mounted() {
    this.selectAll();
    this.timer = setInterval(this.selectAll, 500);
  },
  methods: {

    onPreview(file) {
      console.log(file)
    },
    onSuccess(response, file, fileList) {
      console.log(response, file, fileList)
    },
    beforeRemove(file, fileList) {
      console.log(file, fileList)
    },
    async download(item) {
      try {
        console.log(item.id)
        //const id = {id: id};
        const id = Number(item.id)
        console.log(id)
        const response = await axios({method: 'get', url: `/api5/${id}`, responseType: 'blob',});
        const blob = new Blob([response.data], {type: response.data.type || 'application/octet-stream'});
        // 创建下载链接
        const downloadUrl = window.URL.createObjectURL(blob);
        const link = document.createElement('a');
        link.href = downloadUrl;
        link.download = item.text; // 设置文件名

        // 触发下载
        document.body.appendChild(link);
        link.click();

        // 清理资源
        document.body.removeChild(link);
        window.URL.revokeObjectURL(downloadUrl);

        console.log('文件下载成功');
        //const response = await axios.get('/api5');
      } catch (e) {
      }
    },
    async delete1(item) {
      try {
        console.log(item.id)
        const id = Number(item.id)
        console.log(id)
        const response = await axios({method: 'delete', url: `/api3/${id}`, responseType: 'application/json',});

        this.selectAll();
      } catch (e) {
        console.error("请求失败", e);
      }
    }
    ,
    async selectAll() {
      try {
        const response = await axios(
            {
              url: '/api1',
              method: 'GET'
              , responseType: 'xhr'
              ,
              params: {}
            },
            {
              headers: {
                'Authorization': '',
                'Content-Type': 'application/json'
              },
              timeout: 50000,
              responseType: 'application/json',
              validateStatus: function (status) {
                return status >= 200 && status < 300;
              }
            })

        this.responseData = JSON.parse(response.data);/*.toString().replaceAll("{", " ").replaceAll("}", " ")
            .replaceAll("[", " ").replaceAll("]", " ")
            .replaceAll("'", " ").replaceAll("\"", " ").trim();*/

        //this.responseData=Array(this.responseData);
        console.log(this.responseData);//typeof this.responseData


      } catch (e) {
        console.error("请求失败", e);
      }
    },
    async insert() {
      try {
        const message = {text: this.inputValue, patterm: 1};
        const response = await axios.post('/api2', message);

        this.selectAll();
        this.inputValue = "";








      } catch (e) {
        console.error(e);
      }
    },
    async upload() {
      this.selectAll();
    },async copy(item){



      let inputs=document.createElement("input")     //创建节点
      inputs.value=item.text //给节点赋值
      document.body.appendChild(inputs) //渲染节点(要不然不起作用,可以添加隐藏属性)
      inputs.select() //选中节点
      let  actions =  document.execCommand("Copy") //指定复制命令(返回的是一个boolean类型)

      document.body.removeChild(inputs);
      //alert(actions)
      this.$message.success(actions)

    }
  },
  data() {
    return {
      inputValue: "",
      responseData: []
      , uploadUrl: '/api4'
    };
  }


};
</script>