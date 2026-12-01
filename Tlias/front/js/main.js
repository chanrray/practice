import { createApp } from 'https://unpkg.com/vue@3/dist/vue.esm-browser.js';
import axios from 'https://cdn.jsdelivr.net/npm/axios@1.6.0/+esm'
createApp({
  data() {
    return {
      searchForm: {
        name: '',
        gender: '',
        job: ''
      },
      empList: []
    }
  },
  methods: {
    async search() {
      let result = await axios.get(`https://web-server.itheima.net/emps/list?name=${this.searchForm.name}&gender=${this.searchForm.gender}&job=${this.searchForm.job}`);
      this.empList = result.data.data;
    },
    clear() {
      this.searchForm = { name: '', gender: '', job: '' }
      this.search()
    }
  },
  mounted() {
    this.search()
  },
}).mount('#container')