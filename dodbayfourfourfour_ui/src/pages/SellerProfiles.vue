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
            <sellerProfile-table
            v-if="sellerProfiles && sellerProfiles.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:sellerProfiles="sellerProfiles"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-seller-profiles="getAllSellerProfiles"
             >

            </sellerProfile-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SellerProfileTable from "@/components/SellerProfileTable";
import SellerProfileService from "../services/SellerProfileService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SellerProfileTable,
  },
  data() {
    return {
      sellerProfiles: [],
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
    async getAllSellerProfiles(sortBy='sellerProfileId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SellerProfileService.getAllSellerProfiles(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.sellerProfiles.length) {
					this.sellerProfiles = response.data.sellerProfiles;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching sellerProfiles:", error);
        }
        
      } catch (error) {
        console.error("Error fetching sellerProfile details:", error);
      }
    },
  },
  mounted() {
    this.getAllSellerProfiles();
  },
  created() {
    this.$root.$on('searchQueryForSellerProfilesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSellerProfiles();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSellerProfiles('sellerProfileId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
