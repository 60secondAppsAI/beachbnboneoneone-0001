import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Listings from '../components/Listings.vue';
import ListingDetail from '../components/ListingDetail.vue';
import Hosts from '../components/Hosts.vue';
import HostDetail from '../components/HostDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Bookings from '../components/Bookings.vue';
import BookingDetail from '../components/BookingDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import Images from '../components/Images.vue';
import ImageDetail from '../components/ImageDetail.vue';
import Locations from '../components/Locations.vue';
import LocationDetail from '../components/LocationDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Wishlists from '../components/Wishlists.vue';
import WishlistDetail from '../components/WishlistDetail.vue';
import PropertyTypes from '../components/PropertyTypes.vue';
import PropertyTypeDetail from '../components/PropertyTypeDetail.vue';
import CancellationPolicys from '../components/CancellationPolicys.vue';
import CancellationPolicyDetail from '../components/CancellationPolicyDetail.vue';
import SecurityDeposits from '../components/SecurityDeposits.vue';
import SecurityDepositDetail from '../components/SecurityDepositDetail.vue';
import CleaningFees from '../components/CleaningFees.vue';
import CleaningFeeDetail from '../components/CleaningFeeDetail.vue';
import Discounts from '../components/Discounts.vue';
import DiscountDetail from '../components/DiscountDetail.vue';
import Reports from '../components/Reports.vue';
import ReportDetail from '../components/ReportDetail.vue';
import Forums from '../components/Forums.vue';
import ForumDetail from '../components/ForumDetail.vue';
import Topics from '../components/Topics.vue';
import TopicDetail from '../components/TopicDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/listings',
    name: 'Listings',
    component: Listings
  },
  {
    path: '/listing/:id',
    name: 'ListingDetail',
    component: ListingDetail,
    props: true
  },
  {
    path: '/hosts',
    name: 'Hosts',
    component: Hosts
  },
  {
    path: '/host/:id',
    name: 'HostDetail',
    component: HostDetail,
    props: true
  },
  {
    path: '/guests',
    name: 'Guests',
    component: Guests
  },
  {
    path: '/guest/:id',
    name: 'GuestDetail',
    component: GuestDetail,
    props: true
  },
  {
    path: '/bookings',
    name: 'Bookings',
    component: Bookings
  },
  {
    path: '/booking/:id',
    name: 'BookingDetail',
    component: BookingDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/images',
    name: 'Images',
    component: Images
  },
  {
    path: '/image/:id',
    name: 'ImageDetail',
    component: ImageDetail,
    props: true
  },
  {
    path: '/locations',
    name: 'Locations',
    component: Locations
  },
  {
    path: '/location/:id',
    name: 'LocationDetail',
    component: LocationDetail,
    props: true
  },
  {
    path: '/messages',
    name: 'Messages',
    component: Messages
  },
  {
    path: '/message/:id',
    name: 'MessageDetail',
    component: MessageDetail,
    props: true
  },
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/wishlists',
    name: 'Wishlists',
    component: Wishlists
  },
  {
    path: '/wishlist/:id',
    name: 'WishlistDetail',
    component: WishlistDetail,
    props: true
  },
  {
    path: '/propertyTypes',
    name: 'PropertyTypes',
    component: PropertyTypes
  },
  {
    path: '/propertyType/:id',
    name: 'PropertyTypeDetail',
    component: PropertyTypeDetail,
    props: true
  },
  {
    path: '/cancellationPolicys',
    name: 'CancellationPolicys',
    component: CancellationPolicys
  },
  {
    path: '/cancellationPolicy/:id',
    name: 'CancellationPolicyDetail',
    component: CancellationPolicyDetail,
    props: true
  },
  {
    path: '/securityDeposits',
    name: 'SecurityDeposits',
    component: SecurityDeposits
  },
  {
    path: '/securityDeposit/:id',
    name: 'SecurityDepositDetail',
    component: SecurityDepositDetail,
    props: true
  },
  {
    path: '/cleaningFees',
    name: 'CleaningFees',
    component: CleaningFees
  },
  {
    path: '/cleaningFee/:id',
    name: 'CleaningFeeDetail',
    component: CleaningFeeDetail,
    props: true
  },
  {
    path: '/discounts',
    name: 'Discounts',
    component: Discounts
  },
  {
    path: '/discount/:id',
    name: 'DiscountDetail',
    component: DiscountDetail,
    props: true
  },
  {
    path: '/reports',
    name: 'Reports',
    component: Reports
  },
  {
    path: '/report/:id',
    name: 'ReportDetail',
    component: ReportDetail,
    props: true
  },
  {
    path: '/forums',
    name: 'Forums',
    component: Forums
  },
  {
    path: '/forum/:id',
    name: 'ForumDetail',
    component: ForumDetail,
    props: true
  },
  {
    path: '/topics',
    name: 'Topics',
    component: Topics
  },
  {
    path: '/topic/:id',
    name: 'TopicDetail',
    component: TopicDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
