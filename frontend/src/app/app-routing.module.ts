import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AdminComplaintStatusComponent } from './components/admin-complaint-status/admin-complaint-status.component';
import { AdminAddBillComponent } from './components/admin-add-bill/admin-add-bill.component';
import { DeleteBillComponent } from './components/delete-bill/delete-bill.component';

const routes: Routes = [
  { path: '', redirectTo: '/admin/complaints', pathMatch: 'full' },
  { path: 'admin/complaints', component: AdminComplaintStatusComponent },
  { path: 'admin/add-bill', component: AdminAddBillComponent },
  { path: 'admin/delete-bill', component: DeleteBillComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
