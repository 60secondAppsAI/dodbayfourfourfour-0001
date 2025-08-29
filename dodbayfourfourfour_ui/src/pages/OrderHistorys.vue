<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <orderHistory-table
            v-if="orderHistorys && orderHistorys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:orderHistorys="orderHistorys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-order-historys="getAllOrderHistorys"
             >

            </orderHistory-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import OrderHistoryTable from "@/components/OrderHistoryTable";
import OrderHistoryService from "../services/OrderHistoryService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    OrderHistoryTable,
  },
  data() {
    return {
      orderHistorys: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllOrderHistorys(sortBy='orderHistoryId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await OrderHistoryService.getAllOrderHistorys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.orderHistorys.length) {
					this.orderHistorys = response.data.orderHistorys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching orderHistorys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching orderHistory details:", error);
      }
    },
  },
  mounted() {
    this.getAllOrderHistorys();
  },
  created() {
    this.$root.$on('searchQueryForOrderHistorysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllOrderHistorys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllOrderHistorys('orderHistoryId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
