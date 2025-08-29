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
            <deliveryOptions-table
            v-if="deliveryOptionss && deliveryOptionss.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:deliveryOptionss="deliveryOptionss"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-delivery-optionss="getAllDeliveryOptionss"
             >

            </deliveryOptions-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import DeliveryOptionsTable from "@/components/DeliveryOptionsTable";
import DeliveryOptionsService from "../services/DeliveryOptionsService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    DeliveryOptionsTable,
  },
  data() {
    return {
      deliveryOptionss: [],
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
    async getAllDeliveryOptionss(sortBy='deliveryOptionsId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await DeliveryOptionsService.getAllDeliveryOptionss(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.deliveryOptionss.length) {
					this.deliveryOptionss = response.data.deliveryOptionss;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching deliveryOptionss:", error);
        }
        
      } catch (error) {
        console.error("Error fetching deliveryOptions details:", error);
      }
    },
  },
  mounted() {
    this.getAllDeliveryOptionss();
  },
  created() {
    this.$root.$on('searchQueryForDeliveryOptionssChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllDeliveryOptionss();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllDeliveryOptionss('deliveryOptionsId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
