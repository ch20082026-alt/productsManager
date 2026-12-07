import { Routes } from '@angular/router';
import { Analystics } from './analystics/analystics';
import { Dashboard } from './dashboard/dashboard';
import { Home } from './home/home';
import { Products } from './products/products';
import { Stock } from './stock/stock';

export const routes: Routes = [
    { path: '', redirectTo: 'home', pathMatch: 'full' },
    { path: 'home', component: Home },
    { path: 'products', component: Products },
    { path: 'dashboard', component: Dashboard },
    { path: 'analytics', component: Analystics },
    { path: 'stock', component: Stock },
    { path: '**', redirectTo: 'home' }
];
