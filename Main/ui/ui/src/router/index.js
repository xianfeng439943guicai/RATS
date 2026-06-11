import {createRouter,createMemoryHistory} from 'vue-router'

import message from '@/components/message.vue'
import number from '@/components/number.vue'



const routes=[
    {path:'/',
    redirect:'/index'},
    {
    path:"/index",
component:message
},{path: "/number",component: number}]
const router=createRouter(
    {
        history:createMemoryHistory(),
        routes,
    }
)

export default router;