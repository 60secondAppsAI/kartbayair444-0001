import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Propertys from '../components/Propertys.vue';
import PropertyDetail from '../components/PropertyDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Bookings from '../components/Bookings.vue';
import BookingDetail from '../components/BookingDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import PropertyAmenitys from '../components/PropertyAmenitys.vue';
import PropertyAmenityDetail from '../components/PropertyAmenityDetail.vue';
import Hosts from '../components/Hosts.vue';
import HostDetail from '../components/HostDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import ReservationRequests from '../components/ReservationRequests.vue';
import ReservationRequestDetail from '../components/ReservationRequestDetail.vue';
import Identifications from '../components/Identifications.vue';
import IdentificationDetail from '../components/IdentificationDetail.vue';
import Calendars from '../components/Calendars.vue';
import CalendarDetail from '../components/CalendarDetail.vue';
import CleaningFees from '../components/CleaningFees.vue';
import CleaningFeeDetail from '../components/CleaningFeeDetail.vue';
import CancellationPolicys from '../components/CancellationPolicys.vue';
import CancellationPolicyDetail from '../components/CancellationPolicyDetail.vue';
import SecurityDeposits from '../components/SecurityDeposits.vue';
import SecurityDepositDetail from '../components/SecurityDepositDetail.vue';
import Photos from '../components/Photos.vue';
import PhotoDetail from '../components/PhotoDetail.vue';
import HouseRules from '../components/HouseRules.vue';
import HouseRuleDetail from '../components/HouseRuleDetail.vue';
import Discounts from '../components/Discounts.vue';
import DiscountDetail from '../components/DiscountDetail.vue';
import Insurances from '../components/Insurances.vue';
import InsuranceDetail from '../components/InsuranceDetail.vue';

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
    path: '/propertys',
    name: 'Propertys',
    component: Propertys
  },
  {
    path: '/property/:id',
    name: 'PropertyDetail',
    component: PropertyDetail,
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
    path: '/propertyAmenitys',
    name: 'PropertyAmenitys',
    component: PropertyAmenitys
  },
  {
    path: '/propertyAmenity/:id',
    name: 'PropertyAmenityDetail',
    component: PropertyAmenityDetail,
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
    path: '/reservationRequests',
    name: 'ReservationRequests',
    component: ReservationRequests
  },
  {
    path: '/reservationRequest/:id',
    name: 'ReservationRequestDetail',
    component: ReservationRequestDetail,
    props: true
  },
  {
    path: '/identifications',
    name: 'Identifications',
    component: Identifications
  },
  {
    path: '/identification/:id',
    name: 'IdentificationDetail',
    component: IdentificationDetail,
    props: true
  },
  {
    path: '/calendars',
    name: 'Calendars',
    component: Calendars
  },
  {
    path: '/calendar/:id',
    name: 'CalendarDetail',
    component: CalendarDetail,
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
    path: '/photos',
    name: 'Photos',
    component: Photos
  },
  {
    path: '/photo/:id',
    name: 'PhotoDetail',
    component: PhotoDetail,
    props: true
  },
  {
    path: '/houseRules',
    name: 'HouseRules',
    component: HouseRules
  },
  {
    path: '/houseRule/:id',
    name: 'HouseRuleDetail',
    component: HouseRuleDetail,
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
    path: '/insurances',
    name: 'Insurances',
    component: Insurances
  },
  {
    path: '/insurance/:id',
    name: 'InsuranceDetail',
    component: InsuranceDetail,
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
