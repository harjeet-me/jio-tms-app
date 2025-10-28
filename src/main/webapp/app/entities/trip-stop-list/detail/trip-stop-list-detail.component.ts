import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ITripStopList } from '../trip-stop-list.model';

@Component({
  selector: 'jhi-trip-stop-list-detail',
  templateUrl: './trip-stop-list-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class TripStopListDetailComponent {
  tripStopList = input<ITripStopList | null>(null);

  previousState(): void {
    window.history.back();
  }
}
