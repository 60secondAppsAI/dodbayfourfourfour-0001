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
            <security-table
            v-if="securitys && securitys.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:securitys="securitys"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-securitys="getAllSecuritys"
             >

            </security-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SecurityTable from "@/components/SecurityTable";
import SecurityService from "../services/SecurityService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SecurityTable,
  },
  data() {
    return {
      securitys: [],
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
    async getAllSecuritys(sortBy='securityId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SecurityService.getAllSecuritys(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.securitys.length) {
					this.securitys = response.data.securitys;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching securitys:", error);
        }
        
      } catch (error) {
        console.error("Error fetching security details:", error);
      }
    },
  },
  mounted() {
    this.getAllSecuritys();
  },
  created() {
    this.$root.$on('searchQueryForSecuritysChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSecuritys();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSecuritys('securityId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
