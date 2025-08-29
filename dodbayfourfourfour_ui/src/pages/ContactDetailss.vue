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
            <contactDetails-table
            v-if="contactDetailss && contactDetailss.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:contactDetailss="contactDetailss"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-contact-detailss="getAllContactDetailss"
             >

            </contactDetails-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ContactDetailsTable from "@/components/ContactDetailsTable";
import ContactDetailsService from "../services/ContactDetailsService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ContactDetailsTable,
  },
  data() {
    return {
      contactDetailss: [],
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
    async getAllContactDetailss(sortBy='contactDetailsId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ContactDetailsService.getAllContactDetailss(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.contactDetailss.length) {
					this.contactDetailss = response.data.contactDetailss;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching contactDetailss:", error);
        }
        
      } catch (error) {
        console.error("Error fetching contactDetails details:", error);
      }
    },
  },
  mounted() {
    this.getAllContactDetailss();
  },
  created() {
    this.$root.$on('searchQueryForContactDetailssChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllContactDetailss();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllContactDetailss('contactDetailsId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
