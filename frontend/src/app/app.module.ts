import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { AdminComplaintStatusComponent } from './components/admin-complaint-status/admin-complaint-status.component';
import { AdminAddBillComponent } from './components/admin-add-bill/admin-add-bill.component';
import { DeleteBillComponent } from './components/delete-bill/delete-bill.component';
import { AdminNavbarComponent } from './components/admin-navbar/admin-navbar.component';

@NgModule({
  declarations: [
    AppComponent,
    AdminComplaintStatusComponent,
    AdminAddBillComponent,
    DeleteBillComponent,
    AdminNavbarComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
