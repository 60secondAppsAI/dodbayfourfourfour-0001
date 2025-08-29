
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Seller Profiles</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalSellerProfiles = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalSellerProfiles">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add SellerProfile</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="SellerProfileId" type="text" placeholder="Enter SellerProfileId" v-model="sellerProfileToAdd.sellerProfileId"></base-input>
  <base-input label="Rating" type="text" placeholder="Enter Rating" v-model="sellerProfileToAdd.rating"></base-input>
  <base-input label="Bio" type="text" placeholder="Enter Bio" v-model="sellerProfileToAdd.bio"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">SellerProfiles</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="sellerProfiles" :row-key="record => record.SellerProfileId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="sellerProfileId" slot-scope="dataIndex">
	              	<router-link  :to="`/sellerProfile/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <SellerProfilePictureView :sellerProfiles="sellerProfiles" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import SellerProfileService from "../services/SellerProfileService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import SellerProfilePictureView from './SellerProfilePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const sellerProfilesColumns = [
  "sellerProfileId",
  "sellerProfileId"
]

export default {
  props: {
    sellerProfiles: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    SellerProfilePictureView
  },

  data() {
    return {
      modalSellerProfiles: false,
        isTableView: false,

      columns: [
        {
          title: 'Seller Profile Id',
		dataIndex: 'sellerProfileId',
          visible: true,
          scopedSlots: { customRender: 'sellerProfileId' },
          sorter: true
          //sorter: (a, b) => a.sellerProfileId - b.sellerProfileId,
          //sorter: (a, b) => a.sellerProfileId.localeCompare(b.sellerProfileId),
        },
        {
          title: 'Rating',
		dataIndex: 'rating',
          visible: true,
          scopedSlots: { customRender: 'rating' },
          sorter: true
          //sorter: (a, b) => a.rating - b.rating,
          //sorter: (a, b) => a.rating.localeCompare(b.rating),
        },
        {
          title: 'Bio',
		dataIndex: 'bio',
          visible: true,
          scopedSlots: { customRender: 'bio' },
          sorter: true
          //sorter: (a, b) => a.bio - b.bio,
          //sorter: (a, b) => a.bio.localeCompare(b.bio),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} sellerProfiles`,
			},

			sellerProfiles: [],
			sellerProfileToAdd: {},

			sellerProfilesTable: {
				columns: [...sellerProfilesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'sellerProfileId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForSellerProfilesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderSellerProfilesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let sellerProfilesTableData = [];
			for (let i = 0; i < this.sellerProfiles.length; i++) {
				sellerProfilesTableData.push({
					id: i,
					sellerProfileId: this.sellerProfiles[i].sellerProfileId,
					sellerProfileId: this.sellerProfiles[i].sellerProfileId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-seller-profiles', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToCartDetail(id) {
	      this.$router.push({ name: 'CartDetail', params: { cartId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToAddressDetail(id) {
	      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
	    },
	    routingToSellerProfileDetail(id) {
	      this.$router.push({ name: 'SellerProfileDetail', params: { sellerProfileId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToBookmarkDetail(id) {
	      this.$router.push({ name: 'BookmarkDetail', params: { bookmarkId: id.toString() }})
	    },
	    routingToDeliveryOptionsDetail(id) {
	      this.$router.push({ name: 'DeliveryOptionsDetail', params: { deliveryOptionsId: id.toString() }})
	    },
	    routingToOrderHistoryDetail(id) {
	      this.$router.push({ name: 'OrderHistoryDetail', params: { orderHistoryId: id.toString() }})
	    },
	    routingToContactDetailsDetail(id) {
	      this.$router.push({ name: 'ContactDetailsDetail', params: { contactDetailsId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToSecurityDetail(id) {
	      this.$router.push({ name: 'SecurityDetail', params: { securityId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalSellerProfiles = false;
	
	      const currentDate = new Date().getTime();
	      this.sellerProfileToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.sellerProfileToAdd);
	      console.log(jsonData);
	      
	      const res = await SellerProfileService.addSellerProfile(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderSellerProfilesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.sellerProfile-link {
	color: #11ba81;
}

</style>
