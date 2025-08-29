<template> 


    <div>
        <div class="row card-container">
            <div class="col deliveryOptions-card" v-for="deliveryOptions in deliveryOptionss" :key="deliveryOptions.deliveryOptionsId">
                <div class="deliveryOptions-info">
                
                         <div class="deliveryOptions-image">
                            <img :src="require('@/assets/a01.png')" alt="DeliveryOptions image" class="deliveryOptions-img" />
                        </div>

        		<div class="deliveryOptions-name"><a :href="'#deliveryOptions/' +  deliveryOptions.deliveryOptionsId"  target="_blank" class="deliveryOptions-link">{{ deliveryOptions.method }}</a></div>
		  	        		<div class="deliveryOptions-detail">{{ deliveryOptions.cost }}</div>
	  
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
        deliveryOptionss: Array,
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

.deliveryOptions-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.deliveryOptions-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.deliveryOptions-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.deliveryOptions-info {
    margin-top: 0px;
}

.deliveryOptions-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.deliveryOptions-details p {
    margin-top: 0px;
    text-align: left;
}

.deliveryOptions-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.deliveryOptions-image {
	height: 200px;

}

.deliveryOptions-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
