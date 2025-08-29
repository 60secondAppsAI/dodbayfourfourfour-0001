<template> 


    <div>
        <div class="row card-container">
            <div class="col orderHistory-card" v-for="orderHistory in orderHistorys" :key="orderHistory.orderHistoryId">
                <div class="orderHistory-info">
                
                         <div class="orderHistory-image">
                            <img :src="require('@/assets/a01.png')" alt="OrderHistory image" class="orderHistory-img" />
                        </div>

  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        orderHistorys: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.orderHistory-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.orderHistory-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.orderHistory-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.orderHistory-info {
    margin-top: 0px;
}

.orderHistory-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.orderHistory-details p {
    margin-top: 0px;
    text-align: left;
}

.orderHistory-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.orderHistory-image {
	height: 200px;

}

.orderHistory-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
